package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.LogItemEntity;
import com.xyy.ebike.management.domain.entity.OperationLogEntity;
import com.xyy.ebike.management.domain.entity.SlsLogQueryEntity;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-30 11:17
 */
public interface OperationLogGateway {

    List<OperationLogEntity> page(SlsLogQueryEntity entity);

    List<LogItemEntity> eventTree(String type);

    /**
     * 根据ID查询当前eventType和子集的eventType
     * @param id
     * @return
     */
    List<String>  getEventType(Long id);

    String getType(Long id);

}
