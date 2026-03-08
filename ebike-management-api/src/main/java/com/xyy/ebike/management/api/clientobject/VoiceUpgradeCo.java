package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/13 11:26
 */
@Data
public class VoiceUpgradeCo extends BaseCo{
    /**
     * 主键
     */
    private String id;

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
     * 定制语音范围 0: 为定制过设备 1：全量设备 2：指定imei列表
     */
    private Integer mode;

    public void setId(long id){
        this.id = String.valueOf(id);
    }
}
