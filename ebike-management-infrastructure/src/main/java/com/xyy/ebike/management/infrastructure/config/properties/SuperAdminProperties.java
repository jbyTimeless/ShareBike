package com.xyy.ebike.management.infrastructure.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/22/15:05
 * @Description: des
 */
@Data
@Component
@ConfigurationProperties(prefix = "xyy.super-admin")
public class SuperAdminProperties {

    private List<String> phoneList;
}
