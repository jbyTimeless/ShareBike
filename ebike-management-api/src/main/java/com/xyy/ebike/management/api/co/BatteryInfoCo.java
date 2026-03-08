package com.xyy.ebike.management.api.co;


import lombok.Data;

/**
 * @author JIA BOYAN
 * @date 2025年7月4日
 */
@Data
public class BatteryInfoCo {

    //电池devId
    private String bat_id;


    private String bms_id;


    private Integer soc;

    private Integer soh;

    private Double lat;

    private Double lon;

    private String status;

    private Long ts;

    private String format_ts;

    private Long dev_ts;

    private Long veh_ts;

    private Long bms_ts;


    private Integer v_cell_max;

    private Integer v_cell_min;


    private String faultCode;

    private String name;

    private String level;

    private String createdAt;

    private String createdBy;

    private String maintenedAt;

    private String maintenedType;

    private String maintenedBy;

    private String flowStatus;

    private String subFlowStatus;

    private String location;

    private Integer batteryType;

    private String memberOf;
}
