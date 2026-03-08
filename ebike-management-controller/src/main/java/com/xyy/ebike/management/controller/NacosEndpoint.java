package com.xyy.ebike.management.controller;

import com.alibaba.cloud.nacos.registry.NacosAutoServiceRegistration;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/4/24 19:54
 */
@Slf4j
@RestController
@RequestMapping("/actuator")
public class NacosEndpoint {

    @Autowired
    private NacosAutoServiceRegistration nacosAutoServiceRegistration;

    @PostMapping("/deregisterService")
    public Result<String> deregisterService(HttpServletRequest request){
        if(!StringUtils.equals(request.getServerName(),"localhost")){
            return ResultHelper.exception("只允许localhost请求");
        }
        log.info("nacos实例准备下线");
        nacosAutoServiceRegistration.stop();
        try {
            TimeUnit.SECONDS.sleep(40);
        } catch (InterruptedException e) {
            //ignore
        }
        log.info("nacos实例下线完成");
        return ResultHelper.success("ok");
    }

}
