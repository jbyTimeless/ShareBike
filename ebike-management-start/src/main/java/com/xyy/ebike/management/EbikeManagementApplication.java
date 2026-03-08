package com.xyy.ebike.management;

import com.xyy.ebike.scheduler.annotation.EnableXxlJob;
import com.xyy.redis.annotation.EnableRedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.starter.register.EsMapperScan;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;


@Slf4j
@EnableDiscoveryClient
@SpringBootApplication
@EnableRedisMapper("ebike-management")
@EnableXxlJob
@EnableScheduling
@MapperScan("com.xyy.ebike.management.app.mapper")
@EsMapperScan("com.xyy.ebike.management.app.es.mapper")
public class EbikeManagementApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        SpringApplication springApplication = new SpringApplication(EbikeManagementApplication.class);
        springApplication.setBannerMode(Banner.Mode.OFF);
        ConfigurableApplicationContext context = springApplication.run(args);
        String appName = context.getEnvironment().getProperty("spring.application.name");
        String profiles = context.getEnvironment().getProperty("spring.profiles.active");
        String port = context.getEnvironment().getProperty("server.port");
        int cpuNum = Runtime.getRuntime().availableProcessors();
        long endTime = System.currentTimeMillis();
        double seconds = (endTime - startTime) / 1000.0;
        log.info("====================STARTING SUCCESS appName={} profiles={} port={} cpuNum={} time={}seconds ====================", appName, profiles, port, cpuNum, seconds);
        log.info("====================STARTING SUCCESS appName={} profiles={} port={} cpuNum={} time={}seconds ====================", appName, profiles, port, cpuNum, seconds);
        log.info("====================STARTING SUCCESS appName={} profiles={} port={} cpuNum={} time={}seconds ====================", appName, profiles, port, cpuNum, seconds);
    }

    @Override
    public SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(EbikeManagementApplication.class);
    }
}
