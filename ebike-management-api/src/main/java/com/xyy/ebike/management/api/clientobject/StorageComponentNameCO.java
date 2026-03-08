package com.xyy.ebike.management.api.clientobject;

import lombok.Data;


/**
 * @Description 配件配置名称信息
 * @Author 余孛
 * @Date 2022/4/27 16:30
 */
@Data
public class StorageComponentNameCO extends BaseCo{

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

}
