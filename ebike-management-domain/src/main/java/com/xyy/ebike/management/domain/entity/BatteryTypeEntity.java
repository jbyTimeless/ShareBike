package com.xyy.ebike.management.domain.entity;

import lombok.Data;

/**
 * 电池型号
 *
 * @author wxd
 * @date 2021年10月27日13:53:35
 */
@Data
public class BatteryTypeEntity {

    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     * 电池型号
     */
    private String name;

    /**
     * 电池型号
     */
    private String voltageMapElectricity;

}