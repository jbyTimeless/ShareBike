package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/8 16:08
 */
@Data
public class DeviceUpgradeRecordCo extends BaseCo{

    /**
     * 设备号
     */
    private String imei;

    /**
     * 是否发送过升级命令 0 未发送 1 发送成功 2 发送失败
     */
    private Integer sendCmdStatus;

    /**
     * 升级状态 0 未返回 1：成功 2：失败 3: 已取消
     */
    private Integer status;
}
