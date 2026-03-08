package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.JsonUtils;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.domain.entity.ClientUserRepairEntity;
import com.xyy.ebike.management.domain.gateway.ClientUserRepairGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.ClientUserRepairDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.ClientUserRepairMapper;
import com.xyy.redis.RedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2023-01-05 13:31
 */
@Service
@Slf4j
public class ClientUserRepairGatewayImpl implements ClientUserRepairGateway {

    @Resource
    private ClientUserRepairMapper clientUserRepairMapper;

    @Resource
    private RedisMapper redisMapper;

    @Override
    public Boolean saveOrUpdate(ClientUserRepairEntity entity) {
        ClientUserRepairDO clientUserRepair = ConvertorHelper.copyProperties(entity, ClientUserRepairDO.class);
        clientUserRepair.setRepairIds(JsonUtils.toJson(entity.getRepairIds()));
        ClientUserRepairDO clientUserRepairDO = clientUserRepairMapper.selectOne(new LambdaQueryWrapper<ClientUserRepairDO>().eq(ClientUserRepairDO::getCarModel, entity.getCarModel()).last("limit 1"));
        if (clientUserRepairDO != null) {
            clientUserRepair.setId(clientUserRepairDO.getId());
            clientUserRepairMapper.updateById(clientUserRepair);
        } else {
            clientUserRepairMapper.insert(clientUserRepair);
        }
        redisMapper.delete(ManagementRedisKey.REPAIRS_MODEL_V2.format(CommandContextHolder.getTenantId(), entity.getCarModel()));
        return true;
    }

    @Override
    public ClientUserRepairEntity getByCarModel(String carModel) {
        LambdaQueryWrapper<ClientUserRepairDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ClientUserRepairDO::getCarModel, carModel).last("limit 1");
        ClientUserRepairDO clientUserRepairDO = clientUserRepairMapper.selectOne(wrapper);
        if (clientUserRepairDO != null) {
            ClientUserRepairEntity entity = ConvertorHelper.copyProperties(clientUserRepairDO, ClientUserRepairEntity.class);
            entity.setRepairIds(JSONObject.parseArray(clientUserRepairDO.getRepairIds(), Long.class));
            return entity;
        }
        return null;
    }
}
