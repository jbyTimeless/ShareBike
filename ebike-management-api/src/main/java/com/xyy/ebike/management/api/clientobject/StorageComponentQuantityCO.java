package com.xyy.ebike.management.api.clientobject;

import lombok.Data;


/**
 * @Description 无码库存和已经领用数量
 * @Author 余孛
 * @Date 2022/5/12 14:32
 */
@Data
public class StorageComponentQuantityCO extends BaseCo{


    /**
     * 配件配置信息表的主键id
     */
    private Long id;

    /**
     * 配件名称
     */
    private String componentName;

    /**
     * 有无编码 0-无 1-有
     */
    private Integer existCode;

    /**
     *库存数量
     */
    private Integer stockQuantity;

    /**
     * 领用数量
     */
    private Integer receivedQuantity;
}
