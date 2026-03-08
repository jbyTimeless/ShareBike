package com.xyy.ebike.management.api.clientobject;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/8 14:38
 */
@Data
public class DeviceUpgradeListCo extends BaseCo {
    /**
     * 主键
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 服务区id
     */
    private Long serviceId;

    /**
     * 升级事务开关 0 关闭 1 开启
     */
    private Boolean izUpgradeSwitch;

    /**
     * 需升级设备版本号
     */
    private String originalVersion;

    /**
     * 需升至的目标版本号
     */
    private String targetVersion;

    /**
     * 升级包crc校验值，为空则不校验
     */
    private Integer crc;

    /**
     * 升级配置地址
     */
    private String url;

    /**
     * 升级方式 0: 路径升级 1：指定imei升级
     */
    private Integer mode;

}
