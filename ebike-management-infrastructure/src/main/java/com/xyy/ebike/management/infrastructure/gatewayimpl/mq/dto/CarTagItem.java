package com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/6/6 16:17
 */
@Data
@Accessors(chain = true)
public class CarTagItem {

    private String carId;

    private List<Integer> typeId;

}
