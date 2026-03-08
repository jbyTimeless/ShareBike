package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * @Description TODO
 * @Author 余孛
 * @Date 2022/5/6 16:16
 */
@Data
public class StorageComponentNoEntity extends BaseEntity{

    /**
     * 配件编号
     */
    private String componentNo;


    /**
     * 出入库类型 1-领用出库 2-归还入库
     */
    private Integer operationType;
}
