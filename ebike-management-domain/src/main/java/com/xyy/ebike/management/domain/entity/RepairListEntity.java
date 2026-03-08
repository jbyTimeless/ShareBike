package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/28 14:50
 */
@Data
public class RepairListEntity{

    private String carModel;

    private List<RepairConfigEntity> list;
}
