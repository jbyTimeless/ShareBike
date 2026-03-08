package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/8/30 17:05
 */
@Data
@Accessors(chain = true)
public class TenantBatteryServerEntity extends BaseEntity{

    /**
     * 自增ID
     */
    private Integer id;


    /**
     * 中天appId
     */
    private String appId;

    /**
     * 中天key
     */
    private String key;

}
