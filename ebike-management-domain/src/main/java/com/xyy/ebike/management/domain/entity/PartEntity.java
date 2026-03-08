package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @Description 车辆配件
 * @Date 2021/12/16
 * @Created HTZ
 */
@Accessors(chain = true)
@Data
public class PartEntity {

    /**
     * 配件ID
     */
    private Long id;

    /**
     * 配件类型 0：头盔
     */
    private Integer type;

    /**
     * 头盔 MAC 地址
     */
    private String helmet;

    /**
     * 加盟商ID
     */
    private Long applyId;

}