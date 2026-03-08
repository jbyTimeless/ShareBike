package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 商家端APP数据权限
 *
 * @author wxd
 * @date 2021-11-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_management_app_data_role")
public class AppDataRoleDO extends BaseDO {


    /**
     * 主键ID
     */
    private Long id;


    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 数据类型(1:换电视图；2:挪车视图)
     */
    private Integer type;

    /**
     * 起始车辆编号
     */
    private Integer carIdStart;

    /**
     * 结束车辆编号
     */
    private Integer carIdEnd;

    /**
     * 剩余电量百分比(%)
     */
    private Integer restBattery;

    /**
     * 超长订单时间节点
     */
    private Integer longOrderHour;

    /**
     * 是否过滤骑行中车辆:1-是,0-否
     */
    private Boolean izFilteredRiding;

}