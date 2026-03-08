package com.xyy.ebike.management.app.netty;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.net.*;
import java.util.Enumeration;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 服务器IP地址获取组件（整合宿主机IP、容器IP及网络接口检测逻辑）
 * 优先级：环境变量HOST_IP > 容器IP（Docker环境） > 首选网络接口 > 非回环IPv4地址
 */
@Component
@Data
@Slf4j
public class ServerIpAddress {

    @Value("${server.ip.preferred-interface:}")
    private String preferredInterface;

    @Value("${server.ip.use-container-ip:true}")
    private boolean useContainerIp;

    @Value("${server.ip.interface-name:eth0}")
    private String interfaceName;

    private String ipAddress;
    private String hostName;

    @PostConstruct
    public void init() {
        try {
            InetAddress address = getInetAddress();
            this.ipAddress = address.getHostAddress();
            this.hostName = address.getHostName();
            log.info("最终获取到的服务器IP地址: {}", ipAddress);
        } catch (Exception e) {
            throw new RuntimeException("无法获取服务器IP地址", e);
        }
    }

    /**
     * 核心逻辑：按优先级获取IP地址
     */
    private InetAddress getInetAddress() throws Exception {
        // 1. 最高优先级：从环境变量获取宿主机IP（用户显式指定）
        String hostIp = System.getenv("HOST_IP");
        if (hostIp != null && !hostIp.trim().isEmpty()) {
            InetAddress envAddress = InetAddress.getByName(hostIp.trim());
            log.info("使用环境变量HOST_IP获取到的IP: {}", envAddress.getHostAddress());
            return envAddress;
        }

        // 2. 次优先级：Docker容器环境下，获取容器IP（可通过配置关闭）
        if (useContainerIp && isRunningInDocker()) {
            Optional<InetAddress> containerAddress = getContainerIpAddress();
            if (containerAddress.isPresent()) {
                log.info("Docker环境下获取到的容器IP: {}", containerAddress.get().getHostAddress());
                return containerAddress.get();
            }
        }

        // 3. 第三优先级：从配置的首选网络接口获取
        if (preferredInterface != null && !preferredInterface.trim().isEmpty()) {
            Optional<InetAddress> preferredAddress = getAddressFromPreferredInterface(preferredInterface.trim());
            if (preferredAddress.isPresent()) {
                log.info("从首选网络接口[{}]获取到的IP: {}", preferredInterface, preferredAddress.get().getHostAddress());
                return preferredAddress.get();
            } else {
                log.warn("首选网络接口[{}]未找到有效IP，将尝试其他方式", preferredInterface);
            }
        }

        // 4. 最后：获取第一个非回环的IPv4地址（通用 fallback）
        InetAddress fallbackAddress = getFirstNonLoopbackAddress();
        log.info("使用默认非回环IPv4地址: {}", fallbackAddress.getHostAddress());
        return fallbackAddress;
    }

    /**
     * 检测是否运行在Docker容器中
     */
    private boolean isRunningInDocker() {
        // 方法1：检查cgroup文件（Linux容器通用）
        try (Scanner scanner = new Scanner(Runtime.getRuntime().exec("cat /proc/1/cgroup").getInputStream())) {
            while (scanner.hasNextLine()) {
                if (scanner.nextLine().contains("docker")) {
                    return true;
                }
            }
        } catch (Exception e) {
            log.debug("检测Docker环境时出错（cgroup方式）", e);
        }

        // 方法2：检查容器特征文件（备用）
        try {
            return new java.io.File("/.dockerenv").exists();
        } catch (Exception e) {
            log.debug("检测Docker环境时出错（.dockerenv方式）", e);
        }

        return false;
    }

    /**
     * 从容器中获取指定接口的IP地址（通过解析ip route）
     */
    private Optional<InetAddress> getContainerIpAddress() {
        try {
            // 执行ip route命令解析源IP
            Process process = Runtime.getRuntime().exec("ip route");
            try (Scanner scanner = new Scanner(process.getInputStream())) {
                // 正则匹配：默认路由行中的src IP（针对指定接口）
                Pattern pattern = Pattern.compile("^default.*dev " + interfaceName + ".*src (\\d+\\.\\d+\\.\\d+\\.\\d+)");

                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    Matcher matcher = pattern.matcher(line);
                    if (matcher.find()) {
                        String ip = matcher.group(1);
                        return Optional.of(InetAddress.getByName(ip));
                    }
                }
            }

            // 备选方案：直接从指定网络接口获取
            log.debug("ip route解析失败，尝试从网络接口[{}]直接获取", interfaceName);
            return getAddressFromPreferredInterface(interfaceName);
        } catch (Exception e) {
            log.error("获取容器IP地址失败", e);
            return Optional.empty();
        }
    }

    /**
     * 从指定网络接口获取有效IPv4地址
     */
    private Optional<InetAddress> getAddressFromPreferredInterface(String interfaceName) {
        try {
            NetworkInterface ni = NetworkInterface.getByName(interfaceName);
            if (ni == null) {
                log.warn("网络接口[{}]不存在", interfaceName);
                return Optional.empty();
            }
            if (!ni.isUp()) {
                log.warn("网络接口[{}]处于未启用状态", interfaceName);
                return Optional.empty();
            }

            Enumeration<InetAddress> addresses = ni.getInetAddresses();
            while (addresses.hasMoreElements()) {
                InetAddress addr = addresses.nextElement();
                if (addr instanceof Inet4Address && !addr.isLoopbackAddress()) {
                    return Optional.of(addr);
                }
            }
            log.warn("网络接口[{}]未找到有效IPv4地址", interfaceName);
        } catch (SocketException e) {
            log.error("获取网络接口[{}]地址失败", interfaceName, e);
        }
        return Optional.empty();
    }

    /**
     * 获取第一个非回环的IPv4地址（通用 fallback）
     */
    private InetAddress getFirstNonLoopbackAddress() throws SocketException {
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
        while (interfaces.hasMoreElements()) {
            NetworkInterface ni = interfaces.nextElement();
            if (ni.isUp() && !ni.isLoopback() && !ni.isVirtual()) {
                Enumeration<InetAddress> addresses = ni.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress addr = addresses.nextElement();
                    if (addr instanceof Inet4Address && !addr.isLoopbackAddress()) {
                        return addr;
                    }
                }
            }
        }

        // 最终 fallback：本地主机（通常是127.0.0.1）
        try {
            return InetAddress.getLocalHost();
        } catch (UnknownHostException e) {
            throw new SocketException("无法获取任何有效IP地址");
        }
    }

    /**
     * 检查IP地址是否符合条件
     */
    private boolean isAddressValid(InetAddress address, Predicate<InetAddress> filter) {
        return address != null && !address.isLoopbackAddress() && filter.test(address);
    }
}