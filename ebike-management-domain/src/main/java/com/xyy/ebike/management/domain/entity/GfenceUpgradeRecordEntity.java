package com.xyy.ebike.management.domain.entity;

import com.xyy.ebike.management.common.enums.DeviceUpgradeSendCmdStatusEnum;
import com.xyy.ebike.management.common.enums.DeviceUpgradeStatusEnum;
import lombok.Data;

/**
 * @author liu'jia'qing
 * @description
 * @date 2021/12/13 15:51
 */
@Data
public class GfenceUpgradeRecordEntity extends BaseEntity{

    /**
     * 主键
     */
    private Long id;

    private String imei;

    /**
     * 是否发送过升级命令 下行状态 0 未发送 1 发送成功 2 发送失败 3已取消
     */
    private Integer sendCmdStatus;

    /**
     * 上行升级状态 0 未返回 1：失败 2：成功
     */
    private Integer status;

    /**
     * 升级配置记录id
     */
    private Long configId;

    /**
     * 设备内置围栏版本号
     */
    private Long gfenceVersion;

    private String jobId;

    public void add(String imei,Long configId,String jobId) {
        this.imei = imei;
        this.sendCmdStatus = DeviceUpgradeSendCmdStatusEnum.UNSENT.getCode();
        this.status = DeviceUpgradeStatusEnum.NOT_RETURN.getCode();
        this.configId = configId;
        this.jobId = jobId;
    }

    public void add(String imei,Long configId) {
        this.imei = imei;
        this.sendCmdStatus = DeviceUpgradeSendCmdStatusEnum.UNSENT.getCode();
        this.status = DeviceUpgradeStatusEnum.NOT_RETURN.getCode();
        this.configId = configId;
    }

    private static final String SEND_SUC = "0";

    public void updateSendCmdStatus(String resCode){
        if (resCode.equals(SEND_SUC)){
            this.sendCmdStatus = DeviceUpgradeSendCmdStatusEnum.SENT_SUCCESS.getCode();
        }else {
            this.sendCmdStatus = DeviceUpgradeSendCmdStatusEnum.SENT_FAIL.getCode();
        }
    }
}
