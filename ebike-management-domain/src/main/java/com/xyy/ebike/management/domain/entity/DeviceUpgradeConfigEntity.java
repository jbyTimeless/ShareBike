package com.xyy.ebike.management.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 设备固件升级配置
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-07
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class DeviceUpgradeConfigEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 服务区id
     */
    private Long serviceId;

    /**
     * 服务区名称
     */
    private String serviceName;

    /**
     * 升级事务开关 0 关闭 1 开启
     */
    private Boolean izUpgradeSwitch;

    /**
     * 需升级设备版本号
     */
    private Long originalVersion;

    /**
     * 需升至的目标版本号
     */
    private Long targetVersion;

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
