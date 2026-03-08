package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/28 14:50
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ClientUserRepairEntity extends BaseEntity {

    private Long id;

    private String carModel;

    private List<Long> repairIds;
}
