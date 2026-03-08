package com.xyy.ebike.management.api.clientobject;

import lombok.Data;


/**
 * @Description 配件配置信息
 * @Author 余孛
 * @Date 2022/4/27 16:30
 */
@Data
public class StorageComponentConfigurationCO extends BaseCo{

    /**
     * id用于编辑时候传递参数
     */
    private Long id;

    /**
     * 配件名称
     */
    private String componentName;

    /**
     * 配件类型 1-电池 2-其他 3-RFID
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
     *库存数量
     */
    private Integer stockQuantity;

    /**
     * 领用数量
     */
    private Integer receivedQuantity;

    /**
     * 电压方案ID
     */
    private Long voltagePlanId;

    /**
     * 是否BMS
     */
    private Integer izBms;
}
