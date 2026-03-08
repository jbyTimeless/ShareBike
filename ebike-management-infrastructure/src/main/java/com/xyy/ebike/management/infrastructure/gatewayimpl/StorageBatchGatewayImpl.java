package com.xyy.ebike.management.infrastructure.gatewayimpl;


import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.domain.entity.StorageBatchEntity;
import com.xyy.ebike.management.domain.gateway.StorageBatchGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageBatchDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StorageBatchMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * @Description 批次信息gateway实现
 * @Author 余孛
 * @Date 2022/5/6 15:02
 */
@Service
public class StorageBatchGatewayImpl implements StorageBatchGateway {

    @Autowired
    private StorageBatchMapper storageBatchMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(StorageBatchEntity entity) {
        StorageBatchDO storageBatchDO = ConvertorHelper.copyProperties(entity, StorageBatchDO.class);
        storageBatchMapper.insert(storageBatchDO);
        return storageBatchDO.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer update(StorageBatchEntity entity) {
        StorageBatchDO storageBatchDO = ConvertorHelper.copyProperties(entity, StorageBatchDO.class);
        return storageBatchMapper.updateById(storageBatchDO);
    }

}
