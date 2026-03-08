package com.xyy.ebike.management.api.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


/**
 * @author JIA BOYAN
 * @date 2025/7/25
 * 换电柜远程控制结果实体类
 */
@Data
@TableName("t_management_device_batteryswapcabinet_remoteresult")
public class BatterySwapCabinetRemoteResultDO{
    /**
     * 自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("dev_id")
    private String devId;

    @TableField("door_id")
    private Integer doorId;

    /**
     * 换电柜控制命令
     */
    @TableField("control_id")
    private String controlId;

    /**
     * 本次扫码的用户ID号
     */
    @TableField("user_id")
    private String userId;

    @TableField("result")
    private Integer result;

    /**
     * 控制类型，30表示成功
     */
    @TableField("value")
    private String value;



    @TableField("batSn")
    private String batSn;

    /**
     * 套餐编码
     */
    @TableField("spec")
    private Integer spec;

    /**
     * 还入的仓门号
     */
    @TableField("return_doorId")
    private Integer returnDoorId;

    /**
     * 还入的电池编码
     */
    @TableField("return_batSn")
    private String returnBatSn;

    @TableField("return_batSoc")
    private Integer returnBatSoc;

    /**
     * 取走的仓门号
     */
    @TableField("take_doorId")
    private Integer takeDoorId;

    /**
     * 取走的电池编码
     */
    @TableField("take_batSn")
    private String takeBatSn;

    @TableField("take_batSoc")
    private Integer takeBatSoc;

    /**
     * 过程耗时，单位秒
     */
    @TableField("el_time")
    private Integer elTime;

    /**
     * 操作日志
     */
    @TableField("log")
    private String log;

    @TableField("txn_no")
    private String txnNo;

    @TableField("op")
    private String op;
    /**
     * 错误码
     */
    @TableField("error_code")
    private Integer errorCode;

    /**
     * 记录创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 记录更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("update_time")
    private LocalDateTime updateTime;



    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("operate_time")
    private LocalDateTime operateTime;
}