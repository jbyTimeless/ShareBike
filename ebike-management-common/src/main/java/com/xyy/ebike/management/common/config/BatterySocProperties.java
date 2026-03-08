package com.xyy.ebike.management.common.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

/**
 * @author JIA BOYAN
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "battery.soc")
@RefreshScope
public class BatterySocProperties {

    private List<Integer> THRESHOLDS;

    private List<String> NOTIFY_IDS;

    @PostConstruct
    public void init() {
        if (THRESHOLDS != null && !THRESHOLDS.isEmpty()) {
            THRESHOLDS.sort((a, b) -> Integer.compare(b, a));
            NOTIFY_IDS = new ArrayList<>(THRESHOLDS.size() -1);

            for (int i = 0; i < THRESHOLDS.size() - 1; i++) {
                NOTIFY_IDS.add(THRESHOLDS.get(i) + "-" + THRESHOLDS.get(i + 1));
            }

        }
    }

}
