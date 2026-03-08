package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author wxd
 * @date 2021-11-22 11:38
 */
@Data
public class ChangeBatteryCo {
    private Long id;

    /**
     * 角色ID
     */
    @NotNull
    private Long roleId;

    /**
     * 数据类型(1:换电视图；2:挪车视图)
     */
    @NotNull
    private Integer type;

    /**
     * 起始车辆编号
     */
    @NotNull
    private Integer carIdStart;

    /**
     * 结束车辆编号
     */
    @NotNull
    private Integer carIdEnd;

    /**
     * 超长订单时间节点
     */
    private Integer longOrderHour;

    /**
     * 车辆状态
     */
    private Integer[] carStatus;

}
