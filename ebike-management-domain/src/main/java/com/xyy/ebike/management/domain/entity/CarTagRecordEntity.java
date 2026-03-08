package com.xyy.ebike.management.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.xyy.ebike.management.common.enums.CarTagTaskTypeEnum;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/24 17:30
 */
@Data
@Accessors(chain = true)
@Slf4j
public class CarTagRecordEntity extends BaseEntity{

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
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
     * 告警状态 0 未生成 1 已生成 2 闭合
     */
    private Integer alarmTaskState;

    /**
     * 维修状态 0 未生成 1 已生成 2 闭合
     */
    private Integer fixTaskState;

    /**
     * 是否取消
     */
    private Boolean izCancel;

    /**
     * 取消标时间
     */
    private LocalDateTime cancelAt;

    /**
     * 取消标记人
     */
    private String cancelPin;


   /**
     * 挪车任务id
     */
    private Long moveTaskId;


    /**
     * 维修状态 0 未生成 1 已生成 2 闭合
     */
    private Integer moveTaskState;

    public Boolean izHaveTask(){
        return alarmTaskState != 0 || fixTaskState != 0 || moveTaskState != 0;
    }

    public void closeTask(Integer type){
        if (type.equals(CarTagTaskTypeEnum.ALARM.getCode())){
            closeAlarmTask();
        }
        if (type.equals(CarTagTaskTypeEnum.FIX.getCode())){
            closeFixTask();
        }
        if (type.equals(CarTagTaskTypeEnum.MOVE.getCode())){
            closeMoveTask();
        }
    }

    private void closeMoveTask() {
        this.moveTaskState = 2;
        if (fixTaskState != 1 && alarmTaskState != 1){
            log.info("del car tag record by closeAlarmTask id {}",id);
            this.setIzCancel(true);
        }
    }

    public void closeAlarmTask(){
        this.alarmTaskState = 2;
        if (fixTaskState != 1 && moveTaskState != 1){
            log.info("del car tag record by closeAlarmTask id {}",id);
            this.setIzCancel(true);
        }
    }

    public void closeFixTask(){
        this.fixTaskState = 2;
        if (alarmTaskState != 1 && moveTaskState != 1){
            log.info("del car tag record by closeFixTask id {}",id);
            this.setIzCancel(true);
        }
    }
}
