package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

/**
 * 商家端APP挪车视图配置
 *
 * @author wxd
 * @date 2021-11-22 10:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
public class MoveCarConfigCmd extends Command {

    /**
     * 主键
     */
    private Long id;

    /**
     * 角色ID
     */
    @NotNull
    private Long roleId;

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

    /**
     * 是否过滤骑行中车辆:1-是,0-否
     */
    private Boolean izFilteredRiding;

}
