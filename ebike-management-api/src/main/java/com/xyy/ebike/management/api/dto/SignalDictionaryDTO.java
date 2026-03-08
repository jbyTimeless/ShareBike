package com.xyy.ebike.management.api.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 信号字典数据传输对象
 * 对应数据库表：signal_dictionary
 */
@Data
@TableName("t_management_signal_dictionary") // 指定数据库表名
public class SignalDictionaryDTO {

    /**
     * 主键ID (bigint(20))
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 信号量ID (char(8))
     */
    private String signalId;

    /**
     * 信号量名称 (varchar(128))
     */
    private String signalName;

    /**
     * 数据类型 (enum类型)
     * 实际枚举值需参考数据库定义
     */
    private String dataType;

    /**
     * 单位 (varchar(16))
     */
    private String unit;

    /**
     * 设备类型 (tinyint(4))
     */
    private Byte deviceType;

    /**
     * 描述 (text)
     */
    private String description;
    @TableField(value = "dev_id")
    private String devId;
    /**
     * 创建时间 (datetime(3))
     */
    private LocalDateTime createTime;
       /**
     * 13位流水号
     */
    private Long txnNo;
}