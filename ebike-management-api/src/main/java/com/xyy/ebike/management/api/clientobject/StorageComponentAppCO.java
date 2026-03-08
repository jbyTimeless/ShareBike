package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @Description 配件编号信息
 * @Author 余孛
 * @Date 2022/5/6 17:48
 */
@Data
public class StorageComponentAppCO{

    /**
     * 配件编号
     */
    private String componentNo;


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
     * 领用人
     */
    private String receiver;
}
