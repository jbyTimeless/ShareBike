package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 员工轨迹表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_employee_track")
public class EmployeeTrackDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 轨迹ID
     */
    private Long id;

    /**
     * 用户唯一标识
     */
    private String userPin;

    /**
     * 坐标点集合
     */
    private String pointList;

    /**
     * 操作日志
     */
    private String operationType;

    /**
     * 车辆编号 逗号分割
     */
    private String carIds;

}
