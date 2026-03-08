package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 内置围栏升级配置
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_gfence_upgrade_config")
public class GfenceUpgradeConfigDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 服务区id
     */
    private Long serviceId;

    /**
     * 围栏文件地址
     */
    private String url;

    /**
     * 围栏使能 0:禁止 1:使能 默认:不使能
     */
    private Boolean izFenceEnable;

    private Boolean izCreateRecord;

    /**
     * 上一次使能更新状态 0:禁止 1:使能 默认:不使能
     */
    private Boolean oldIzFenceEnable;

    /**
     * 围栏文件的CRC16-CCITT
     */
    private Integer crc;

    /**
     * 使能定时 0：未定时 1：定时
     */
    private Boolean izTimerEnable;

    /**
     * 围栏文件版本号
     */
    private Long gfenceVersion;


}
