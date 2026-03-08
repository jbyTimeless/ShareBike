package com.xyy.ebike.management.api.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @Description 有编号配件出入库请求参数
 * @Author 余孛
 * @Date 2022/5/7 10:21
 */
@Data
public class StorageRecordDetailDTO implements Serializable {

    /**
     * 配件编号
     */
    private String componentNo;

    /**
     * 配件类型 1-电池
     */
    private Integer componentClassify;

    /**
     * 配件名称
     */
    private String componentName;

    /**
     * 配件品牌
     */
    private String brand;
}
