package com.xyy.ebike.management.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.List;

/**
 * TODO
 *
 * @author yan'yu
 * @date 2022/11/19 14:37
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HasRecordEntity {

    private Integer typeId;

    private List<String> carIds;

    private List<String> imeis;

    public void setCarIds(String carId) {
        String[] split = carId.split(",");
        this.carIds = Arrays.asList(split);
    }

    public void setCarIds(List<String> carIds) {
        this.carIds = carIds;
    }
}
