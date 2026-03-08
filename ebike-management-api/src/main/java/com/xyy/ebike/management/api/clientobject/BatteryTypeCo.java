package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/8 11:11
 */
@Data
public class BatteryTypeCo {
    /**
     * 电池类型ID
     */
    private String id;

    /**
     * 电池型号
     */
    private String name;

    public void setId(Long id){
        this.id = String.valueOf(id);
    }
}
