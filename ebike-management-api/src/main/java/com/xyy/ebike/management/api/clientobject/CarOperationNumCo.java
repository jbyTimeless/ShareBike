package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 10:50
 */
@Data
public class CarOperationNumCo extends BaseCo{

    /**
     * 服务区ID
     */
    private Long serviceId;

    /**
     * 车辆数
     */
    private Integer count;
}
