package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 车辆标签 entity
 * @author liu'jia'qing
 * @date 2022/4/18 11:16
 */
@Data
@Accessors(chain = true)
public class CarTagTypeEntity extends BaseEntity{

    /**
     * 主键ID
     */
    private Integer id;

    private Integer typeId;

    /**
     * 标签名称
     */
    private String name;

    private Boolean izEnable;

}
