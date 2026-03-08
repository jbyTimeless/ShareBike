package com.xyy.ebike.management.domain.entity;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import lombok.Data;

/**
 * SLS日志查询服务实体类
 *
 * @author wxd
 * @date 2021-11-30 11:11
 */
@Data
public class SlsLogQueryEntity {

    /**
     * 页码
     */
    int pageNum;
    /**
     * 每页条数
     */
    int pageSize;
    /**
     * 是否倒序
     */
    boolean reverse;
    /**
     * 开始时间 (秒级时间戳)
     */
    Integer startTime;
    /**
     * 结束时间
     */
    Integer entTime;

    OperationLogEntity operationLogEntity;

    public void carSwitchLockLogQry(OperationLogEntity operationLogEntity){
        this.pageNum = -1;
        this.pageSize = -1;
        if (startTime == null){
            this.startTime =(int)(System.currentTimeMillis() / 1000) - 60*60*24*7;
        }
        if (entTime == null){
            this.entTime =(int)(System.currentTimeMillis() / 1000);
        }
        operationLogEntity.setPlatform("ios,android,pc");
        operationLogEntity.setEventType(OperationTypeEnum.ECU_ACC_ON_COMMAND.getCode()+","+OperationTypeEnum.ECU_DEFEND_ON_COMMAND.getCode());
        operationLogEntity.setTenantId(CommandContextHolder.getTenantId());
        this.operationLogEntity = operationLogEntity;
    }

}
