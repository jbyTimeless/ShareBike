package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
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
@TableName("t_management_device")
public class DeviceDO extends BaseDO {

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
     * 版本对应的imei数量
     */
    @TableField(exist = false)
    private Integer count;
}