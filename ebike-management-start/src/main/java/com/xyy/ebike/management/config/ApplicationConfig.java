package com.xyy.ebike.management.config;

import com.xyy.ebike.management.common.config.ApplicationProperties;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ali.strategy.AliSmsRpcStrategy;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.cl.strategy.ClSmsRpcStrategy;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.factory.MapRpcImplFactory;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.factory.PushRpcImplFactory;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.factory.SmsRpcImplFactory;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.strategy.JpushRpcStrategy;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.GaodeMapStrategy;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.google.GoogleMapStrategy;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/9/22 1:35 下午
 */
@Configuration
@ComponentScan("com.xyy")
@EnableFeignClients(basePackages = {
        "com.xyy.ebike.fence.api",
        "com.xyy.ebike.device.paas.api",
        "com.xyy.ebike.rent.api",
        "com.xyy.ebike.user.api",
        "com.xxl.job.admin.api",
        "com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.operation",
        "com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ztBattery"
})
@EnableConfigurationProperties(ApplicationProperties.class)
public class ApplicationConfig {

    /**
     * i18n Bean 配置
     *
     * @return
     */
    @Bean
    public ResourceBundleMessageSource messageSource() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.addBasenames("i18n/msgcode", "i18n/msg");
        return messageSource;
    }

    @Bean
    public AliSmsRpcStrategy aliSmsRpcStrategy() {
        return SmsRpcImplFactory.aliSms();
    }

    @Bean
    public ClSmsRpcStrategy clSmsRpcStrategy() {
        return SmsRpcImplFactory.cl();
    }

    @Bean
    public JpushRpcStrategy jpushRpcStrategy() {
        return PushRpcImplFactory.jgPush();
    }

    @Bean
    public GaodeMapStrategy gaodeMapStrategy() {
        return MapRpcImplFactory.gaodeMapStrategy();
    }

    @Bean
    public GoogleMapStrategy googleMapStrategy() {
        return MapRpcImplFactory.googleMapStrategy();
    }
}
