package com.xyy.ebike.management.domain.entity;

import com.xyy.ebike.management.common.enums.DeviceUpgradeSendCmdStatusEnum;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2021/12/9 15:52
 */
@Data
@Accessors(chain = true)
public class VoiceUpgradeRecordEntity extends BaseEntity{

    /**
     * 主键
     */
    private Long id;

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


    /**
     * 任务id
     */
    private String jobId;

    private static final String SEND_SUC = "0";

    public void updateSendCmdStatus(String resCode){
        if (resCode.equals(SEND_SUC)){
            this.sendCmdStatus = DeviceUpgradeSendCmdStatusEnum.SENT_SUCCESS.getCode();
        }else {
            this.sendCmdStatus = DeviceUpgradeSendCmdStatusEnum.SENT_FAIL.getCode();
        }
    }
}
