package com.xyy.ebike.management.api.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * @author JIA BOYAN
 * @date 2025/8/22
 * 禁用的门信息表数据对象
 * 对应数据库表：disabled_doors
 * 用于存储柜体中被禁用的门的相关信息
 */
@Data
@TableName("disabled_doors")
public class DisabledDoorsDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 记录唯一标识
     * 随机生成的36位唯一字符串，由后端生成后传入
     * 对应数据库字段：id
     */
    @TableId(value = "id", type = IdType.INPUT)
    private String id;

    /**
     * 柜体编号
     * 标识该门所属的柜体唯一编号
     * 对应数据库字段：cabinet_no
     */
    @TableField("cabinet_no")
    private String cabinetNo;

    /**
     * 主板编号
     * 关联设备表的dev_id字段，标识控制该门的主板编号
     * 对应数据库字段：mainboard_no
     */
    @TableField("mainboard_no")
    private String mainboardNo;

    /**
     * 柜门ID
     * 标识同一柜体中的具体门编号，通常为整数序列
     * 对应数据库字段：door_id
     */
    @TableField("door_id")
    private Integer doorId;

    /**
     * 是否禁用状态
     * 1：启用状态，0：禁用状态
     * 对应数据库字段：is_enabled
     */
    @TableField("is_enabled")
    private Integer isEnabled;

    /**
     * 禁用原因说明
     * 记录该门被禁用的具体原因，可为空
     * 对应数据库字段：reason
     */
    @TableField("reason")
    private String reason;
}
