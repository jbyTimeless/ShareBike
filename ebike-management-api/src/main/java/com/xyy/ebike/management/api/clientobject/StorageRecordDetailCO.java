package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @Description 出入库记录信息明细
 * @Author 余孛
 * @Date 2022/4/27 20:17
 */
@Data
public class StorageRecordDetailCO extends BaseCo{

    /**
     * 明细主键id
     */
    private Long id;

    /**
     * 出入库信息主键id
     */
    private Long recordId;

    /**
     * 配件编号
     */
    private String componentNo;

    /**
     * 品牌
     */
    private String brand;

    /**
     * 领用人
     */
    private String receiver;
}
