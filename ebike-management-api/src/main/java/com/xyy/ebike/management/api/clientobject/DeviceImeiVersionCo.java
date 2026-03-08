package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/8 10:23
 */
@Data
public class DeviceImeiVersionCo {

    /**
     * 设备版本号
     */
    private String dVersion;

    /**
     * 数量
     */
    private Integer count;

    public void setDVersion(Integer dVersion){
        this.dVersion = ((dVersion & 0xff0000) >> 16) +"."+ ((dVersion & 0xff00) >> 8) +"."+ (dVersion & 0xff);
    }
}
