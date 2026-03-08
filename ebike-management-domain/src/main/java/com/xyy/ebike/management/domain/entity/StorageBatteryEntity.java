package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * @Description 仓库电池实体
 * @Author 余孛
 * @Date 2022/5/5 19:28
 */
@Data
public class StorageBatteryEntity extends BaseEntity {

    /**
     * 电池编号
     */
    private String batterySn;

    /**
     * 是否BMS电池
     */
    private Integer izBms;

    /**
     * 配置ID
     */
    private Long configId;
    /**
     * 电压方案ID
     */
    private Long voltagePlanId;

}
