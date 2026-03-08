package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/06/28/14:11
 * @Description: des
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressCo {

    /**
     * 地理名称
     */
    private String name;
    /**
     * 地区编号
     */
    private String adcode;
    /**
     *
     */
    private String area;


}
