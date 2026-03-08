package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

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
@Accessors(chain = true)
public class EmployeeTrackEntity extends BaseEntity {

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
     * 员工姓名
     */
    private String name;

    /**
     * 员工电话
     */
    private String phone;

    /**
     * 坐标点集合
     */
    private String pointList;

    /**
     * 操作日志
     */
    private String operationType;

    /**
     * 车辆编号
     */
    private String carIds;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

}
