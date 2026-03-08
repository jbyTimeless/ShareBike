package com.xyy.ebike.management.runner;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/9/30 10:20 上午
 */
@Slf4j
public class WebRunner implements CommandLineRunner {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    @Value("${server.port}")
    private Integer port;

    @Override
    public void run(String... args) throws Exception {
        String url = "http://127.0.0.1:"+port+contextPath+"/actuator/health";
        ResponseEntity<String> responseEntity = restTemplate.getForEntity(url, String.class);
        log.info("heartbeat response={}",responseEntity.getBody());
    }
}
