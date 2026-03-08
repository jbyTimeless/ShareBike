package com.xyy.ebike.management.api.clientobject;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/9/17 16:21
 */
@Getter
@Setter
public class RepairItem implements Serializable {

    /**
     * 报修ID
     */
    private Long id;

    /**
     * 故障内容
     */
    private String content;

    /**
     * 类型
     */
    private Integer type;

    /**
     * 报修项是否触发车辆故障
     */
    private Boolean izStop;

    /**
     * 车类型  0、1、2
     */
    private String model;
}
