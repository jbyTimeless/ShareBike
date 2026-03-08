package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author 余孛
 * @Date 2022/5/5 19:28
 */
@Data
public class StorageComponentEntity extends BaseEntity{

    /**
     * 配件id
     */
    private Long id;
    /**
     * 配件编号
     */
    private String componentNo;

    /**
     * 旧的配件编号,只有rfid才会上传
     */
    private String oldComponentNo;

    /**
     * 配件名称
     */
    private String componentName;

    /**
     * 批次表t_management_storage_batch主键id
     */
    private Long batchId;

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 资产位置 1-在库 2-离库
     */
    private Integer stockState;

    /**
     * 循环次数
     */
    private Integer cycleTimes;

    /**
     * 入库时间
     */
    private LocalDateTime warehousingTime;

    private Long configId;
}
