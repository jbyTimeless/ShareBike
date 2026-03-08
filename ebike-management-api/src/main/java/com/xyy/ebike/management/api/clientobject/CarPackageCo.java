package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/1/4 15:38
 */
@Data
public class CarPackageCo extends BaseCo {

    /**
     * 车辆套餐ID
     */
    private Long id;

    /**
     * 套餐名称
     */
    private String name;

    /**
     * 车辆数量
     */
    private Integer carNumber;

    /**
     * 租户上架车辆总数
     */
    private Integer onlineCarNumber;

}
