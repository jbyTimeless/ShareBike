package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/1/14 13:56
 */
@Data
public class EmployeeTrackCo extends BaseCo {

    /**
     * 轨迹ID
     */
    private Long id;

    /**
     * 用户唯一标识
     */
    private String userPin;

    /**
     * 员工电话
     */
    private String phone;

    /**
     * 员工姓名
     */
    private String name;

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
