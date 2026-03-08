package com.xyy.ebike.management.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * @author JIA BOYAN
 * 异步线程池配置
 */
@Configuration
@EnableAsync
public class AsyncConfig {

    /**
     * ES 专用异步线程池
     */
    @Bean("esAsyncExecutor")
    public ThreadPoolTaskExecutor esAsyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // 核心线程数（根据CPU核心数配置，如4核配置4）
        executor.setCorePoolSize(4);
        // 最大线程数
        executor.setMaxPoolSize(8);
        // 队列容量（超出核心线程后，任务先放入队列）
        executor.setQueueCapacity(1000);
        // 线程空闲时间（秒）
        executor.setKeepAliveSeconds(60);
        // 线程名称前缀（便于日志区分）
        executor.setThreadNamePrefix("es-async-");
        // 拒绝策略（队列满时，由提交任务的线程执行，避免丢失）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 初始化
        executor.initialize();
        return executor;
    }

    @Bean("esAsyncBatteryExecutor")
    public ThreadPoolTaskExecutor esAsyncBatteryExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // 核心线程数（根据CPU核心数配置，如4核配置4）
        executor.setCorePoolSize(4);
        // 最大线程数
        executor.setMaxPoolSize(8);
        // 队列容量（超出核心线程后，任务先放入队列）
        executor.setQueueCapacity(1000);
        // 线程空闲时间（秒）
        executor.setKeepAliveSeconds(60);
        // 线程名称前缀（便于日志区分）
        executor.setThreadNamePrefix("es-battery-async-");
        // 拒绝策略（队列满时，由提交任务的线程执行，避免丢失）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 初始化
        executor.initialize();
        return executor;
    }

    @Bean("esDTOAsyncExecutor")
    public ThreadPoolTaskExecutor esDTOAsyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // 核心线程数（根据CPU核心数配置，如4核配置4）
        executor.setCorePoolSize(4);
        // 最大线程数
        executor.setMaxPoolSize(8);
        // 队列容量（超出核心线程后，任务先放入队列）
        executor.setQueueCapacity(1000);
        // 线程空闲时间（秒）
        executor.setKeepAliveSeconds(60);
        // 线程名称前缀（便于日志区分）
        executor.setThreadNamePrefix("es-dto-async-");
        // 拒绝策略（队列满时，由提交任务的线程执行，避免丢失）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 初始化
        executor.initialize();
        return executor;
    }

    @Bean("remoteControlResultExecutor")
    public ThreadPoolTaskExecutor remoteControlResultExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // 核心线程数（根据CPU核心数配置，如4核配置4）
        executor.setCorePoolSize(4);
        // 最大线程数
        executor.setMaxPoolSize(8);
        // 队列容量（超出核心线程后，任务先放入队列）
        executor.setQueueCapacity(1000);
        // 线程空闲时间（秒）
        executor.setKeepAliveSeconds(60);
        // 线程名称前缀（便于日志区分）
        executor.setThreadNamePrefix("remote-control-async-");
        // 拒绝策略（队列满时，由提交任务的线程执行，避免丢失）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 初始化
        executor.initialize();
        return executor;
    }

    @Bean(name = "batteryCheckSocExecutor")
    public ThreadPoolTaskExecutor batteryCheckExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(10);
        executor.setMaxPoolSize(50);
        executor.setQueueCapacity(10000);
        executor.setThreadNamePrefix("battery-check-soc-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        executor.initialize();
        return executor;
    }

    @Bean("returnCommonResultExecutor")
    public ThreadPoolTaskExecutor returnCommonResultExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // 核心线程数（根据CPU核心数配置，如4核配置4）
        executor.setCorePoolSize(4);
        // 最大线程数
        executor.setMaxPoolSize(8);
        // 队列容量（超出核心线程后，任务先放入队列）
        executor.setQueueCapacity(1000);
        // 线程空闲时间（秒）
        executor.setKeepAliveSeconds(60);
        // 线程名称前缀（便于日志区分）
        executor.setThreadNamePrefix("return-common-async-");
        // 拒绝策略（队列满时，由提交任务的线程执行，避免丢失）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 初始化
        executor.initialize();
        return executor;
    }

    /**
     * 主端口业务线程池（避免阻塞Netty IO线程）
     */
    @Bean(name = "businessExecutor")
    public ThreadPoolTaskExecutor businessExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // 核心线程数（根据CPU核心数调整，示例：CPU核心数 * 2）
        executor.setCorePoolSize(Runtime.getRuntime().availableProcessors() * 2);
        // 最大线程数
        executor.setMaxPoolSize(Runtime.getRuntime().availableProcessors() * 4);
        // 队列容量（超出核心线程后缓存任务）
        executor.setQueueCapacity(1024);
        // 线程空闲时间（超过核心线程的线程，空闲30秒后销毁）
        executor.setKeepAliveSeconds(30);
        // 线程名称前缀（便于日志排查）
        executor.setThreadNamePrefix("netty-main-business-");
        // 拒绝策略（队列满时，由提交任务的线程（IO线程）执行，避免任务丢失）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 初始化
        executor.initialize();
        return executor;
    }
}