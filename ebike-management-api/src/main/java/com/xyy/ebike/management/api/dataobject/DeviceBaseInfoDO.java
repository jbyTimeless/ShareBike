package com.xyy.ebike.management.api.dataobject;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备基础信息表
 *
 * @author JIA BOYAN
 * @date 2025-06-17 12:50
 */
@Data
@TableName("t_management_device_base_info") // 对应数据库表名
public class DeviceBaseInfoDO {

    @TableId(type = IdType.AUTO) // 主键自增
    private Long id;

    // 设备ID
    @TableField(value = "dev_id")
    private String devId;

    // 设备类型：1=电池, 2=换电柜
    @TableField(value = "dev_type")
    private Integer devType;

    @TableField(value = "imei")
    private String imei;

    // IMSI号
    private String imsi;

    // 硬件版本
    private String hardwareVersion;

    // 软件版本
    private String softwareVersion;

    // 协议版本
    private String protocolVersion;

    // 更新时间 (datetime(3)类型)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private LocalDateTime updateTime;

}