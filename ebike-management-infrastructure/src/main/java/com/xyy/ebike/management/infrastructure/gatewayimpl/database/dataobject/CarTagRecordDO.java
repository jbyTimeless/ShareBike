package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/4/18 14:56
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_management_car_tag_record")
public class CarTagRecordDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private Long serviceId;

    /**
     * 车辆编号
     */
    private String carId;

    /**
     * 车辆标签类型id
     */
    private Integer typeId;

    /**
     * 告警任务id
     */
    private Long alarmTaskId;

    /**
     * 维修任务id
     */
    private Long fixTaskId;

    /**
     * 挪车任务id
     */
    private Long moveTaskId;

    /**
     * 挪车任务状态
     */
    private Integer moveTaskState;

    /**
     * 告警任务id
     */
    private Integer alarmTaskState;

    /**
     * 维修任务id
     */
    private Integer fixTaskState;

    private Boolean izCancel;

    private LocalDateTime cancelAt;

    private String cancelPin;

}
