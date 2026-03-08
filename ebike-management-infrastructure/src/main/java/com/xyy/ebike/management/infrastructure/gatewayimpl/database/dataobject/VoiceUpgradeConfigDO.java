package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 语音升级配置表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_voice_upgrade_configs")
public class VoiceUpgradeConfigDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 语音id 列表
     */
    private String indexList;

    /**
     * 服务区id
     */
    private Long serviceId;

    /**
     * 升级事务开关 0 关闭 1 开启
     */
    private Boolean izUpgradeSwitch;

    /**
     * 语音类型
     */
    private Integer type;

    /**
     * 语音文件CRC16-CCITT校验值
     */
    private Integer crc;

    /**
     * 语音文件地址
     */
    private String url;

    /**
     * 定制语音范围 0: 为定制过设备 1：全量设备 2：指定imei列表 
     */
    private Integer mode;


}
