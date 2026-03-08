package com.xyy.ebike.management.api.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liu'jia'qing
 * @description
 * @date 2022/6/6 14:27
 */
@Data
public class CarTagTypeSortItem {

    @NotNull
    private Integer id;

    @NotNull
    private Integer sort;
}
