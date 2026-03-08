package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2021/12/9 15:52
 */
@Data
public class VoiceUpgradeConfigEntity extends BaseEntity{

    /**
     * 主键
     */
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
