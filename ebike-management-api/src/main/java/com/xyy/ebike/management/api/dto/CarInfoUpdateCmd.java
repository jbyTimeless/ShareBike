package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

/**
 * 修改车辆信息
 *
 * @author wxd
 * @date 2021-10-29
 */
@Data
public class CarInfoUpdateCmd extends Command {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 车牌号
     */
    private String carNo;

    /**
     * 品牌
     */
    private String brand;
    /**
     * 品牌
     */
    private String model;

    /**
     * 地区编码
     */
    private String area;

    /**
     * 是否有头盔
     */
    private String helmet;

    /**
     * 电压方案ID
     */
    private Long voltagePlanId;

    /**
     * 一键还车
     */
    private String oneClickReturn;

}