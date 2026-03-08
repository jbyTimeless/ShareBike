package com.xyy.ebike.management.api.co;

import lombok.Data;
import java.util.Date;

@Data
public class BatteryMapCo {
    // 保持JSON字段原名
    private Integer user_id;
    private String id;
    private Integer site_id;
    private String area;
    private String site_name;

    // 电池信息字段保持原名
    private String battery_sn;
    private String to_be_traced;
    private String losted_at;
    private String status;
    private String end_time;
    private Long battery_id;

    // 嵌套状态类
    private BatteryStatus battery_status;

    @Data
    public static class BatteryStatus {
        private Double lat;
        private Double lng;
        private Integer soc;
        private String soh;
        private Long ts;
    }
}