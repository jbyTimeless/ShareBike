package com.xyy.ebike.management.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.xyy.ebike.management.common.enums.DeviceUpgradeSendCmdStatusEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 设备升级记录表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-07
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class DeviceUpgradeRecordEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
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
     * 升级状态 0 未返回 1：成功 2：失败 3已取消
     */
    private Integer status;

    /**
     * 升级配置记录id
     */
    private Long configId;

    /**
     * 设备版本号
     */
    private Long deviceVersion;

    /**
     * 任务id
     */
    private String jobId;

    /**
     * 升级次数
     */
    private Integer upgradeCount;

    private static final String SEND_SUC = "0";

    public void updateSendCmdStatus(String resCode){
        if (resCode.equals(SEND_SUC)){
            this.sendCmdStatus = DeviceUpgradeSendCmdStatusEnum.SENT_SUCCESS.getCode();
        }else {
            this.sendCmdStatus = DeviceUpgradeSendCmdStatusEnum.SENT_FAIL.getCode();
        }
    }

    public Integer addAndGetUpgradeCount(){
        return ++ upgradeCount;
    }

}
