package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * @Description 有编号配件出入库记录信息明细
 * @Author 余孛
 * @Date 2022/5/7 13:46
 */
@Data
public class StorageRecordDetailEntity extends BaseEntity {

    /**
     * 记录明细id
     */
    private Long id;

    /**
     * 记录信息id（recordId）
     */
    private Long recordId;

    /**
     * 配件编号
     */
    private String componentNo;

    /**
     * 配件品牌
     */
    private String brand;

    /**
     * 配件类型 1-电池
     */
    private Integer componentClassify;

    /**
     * 配件名称
     */
    private String componentName;

    /**
     * 领用人
     */
    private String receiver;

}
