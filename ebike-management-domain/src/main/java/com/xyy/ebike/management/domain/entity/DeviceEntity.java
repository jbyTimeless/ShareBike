package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 设备信息表
 *
 * @author wxd
 * @date 2021-11-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DeviceEntity extends BaseEntity {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 设备号
     */
    private String imei;

    /**
     * 设备SNcode
     */
    private String snCode;

    /**
     * 设备型号
     */
    private Integer type;

    /**
     * 设备版本
     */
    private Long dVersion;

    /**
     * imsi号
     */
    private String imsi;

    /**
     * 是否被退货 0 否 1 是
     */
    private Integer izRefunded;

    /**
     * 加盟商ID
     */
    private Long applyId;

    /**
     * 数量
     */
    private Integer count;
}