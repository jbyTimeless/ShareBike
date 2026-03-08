package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Size;
import java.io.Serializable;

/**
 * @Author: miusen
 * @DateTime: 2021/12/21 14:27
 * @Description: TODO
 */
@Data
@NoArgsConstructor
public class Location implements Serializable {

    private String longitude;
    private String latitude;

    public Location(String longitude, String latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
    }

}
