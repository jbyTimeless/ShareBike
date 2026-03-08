package com.xyy.ebike.management.api.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备告警记录表
 *
 * @author JIA BOYAN
 * @date 2025-06-17 12:50
 */
@Data
@TableName("t_management_device_alarm_data")
public class DeviceAlarmDataDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("alert_id")
    private String alertId;

    @TableField("message_id")
    private Long messageId;

    @TableField("signal_id")
    private String signalId;

    @TableField("alarm_time")
    private Long alarmTime;

    @TableField("alarm_desc")
    private String alarmDesc;

    @TableField("alarm_flag")
    private Integer alarmFlag;

    @TableField("door_id")
    private Integer doorId;

    @TableField("battery_id")
    private String batteryId;

    @TableField("user_id")
    private String userId;

    @TableField("txn_no")
    private Long txnNo;

    @TableField("dev_id")
    private String devId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private LocalDateTime createTime;
}