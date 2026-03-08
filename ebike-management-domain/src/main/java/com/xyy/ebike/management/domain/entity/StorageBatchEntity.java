package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * @Description 批次信息
 * @Author 余孛
 * @Date 2022/5/6 13:34
 */
@Data
public class StorageBatchEntity extends BaseEntity{

    /**
     * 批次id
     */
    private Long id;
    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 配件配置信息表的主键id
     */
    private Long storageComponentId;

    /**
     * 配件类型 1-电池
     */
    private Integer componentClassify;


    /**
     * 入库数量
     */
    private Integer storageQuantity;
}
