package com.xyy.ebike.management.api.clientobject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2023/1/9 17:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckCarListInServiceIdCo {

    private List<String> inServiceCar;

    private List<String> notInServiceCar;
}
