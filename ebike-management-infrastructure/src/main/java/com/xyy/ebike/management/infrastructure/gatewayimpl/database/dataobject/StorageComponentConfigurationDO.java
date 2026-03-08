package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description t_management_storage_component_configuration实体类
 * @Author 余孛
 * @Date 2022/5/5 11:19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_storage_component_configuration")
public class StorageComponentConfigurationDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 配件名称
     */
    private String componentName;

    /**
     * 配件类型 1-电池
     */
    private Integer componentClassify;

    /**
     * 品牌
     */
    private String brand;

    /**
     * 有无编码 0-无 1-有
     */
    private Integer existCode;

    /**
     * 建议维修阈值
     */
    private Integer repairMaximum;

    /**
     * 建议报废阈值
     */
    private Integer abandonMaximum;


    /**
     * 启用禁用状态 0-禁用 1-启用
     */
    private Integer isEnable;

    /**
     * 库存数量(跟随出库入库进行减少增加)
     */
    private Integer stockQuantity;

    /**
     * 领用数量(跟随出库入库进行减少增加)
     */
    private Integer receivedQuantity;

    /**
     * 电压方案ID
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Long voltagePlanId;

    /**
     * 是否BMS电池 ->电池型号
     */
    private Integer izBms;
}
