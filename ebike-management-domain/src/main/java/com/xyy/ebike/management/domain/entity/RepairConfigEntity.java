package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/28 14:50
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RepairConfigEntity extends BaseEntity{
    /**
     * 报修配置ID
     */
    private Long id;

    /**
     * 故障内容
     */
    private String content;

    private Integer type;

    private String carModel;

    private Boolean izStop;

    private Boolean izClientUserRepair = false;
}
