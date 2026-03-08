package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/13 11:29
 */
@Data
public class VoiceUpgradeRecordCo extends BaseCo{

    /**
     * 主键
     */
    private String id;

    /**
     * 设备号
     */
    private String imei;

    /**
     * 是否发送过升级命令 0 未发送 1 发送成功 2 发送失败
     */
    private Integer sendCmdStatus;

    /**
     * 升级状态 0 未返回 1：失败 2：成功
     */
    private Integer status;

    /**
     * 升级配置记录id
     */
    private Long configId;

    /**
     * 语音类型
     */
    private Integer type;

    public void setId(long id){
        this.id = String.valueOf(id);
    }
}
