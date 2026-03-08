package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.domain.entity.PartEntity;
import com.xyy.ebike.management.domain.gateway.PartGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.PartDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.PartMapper;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @Description
 * @Date 2021/12/20
 * @Created HTZ
 */
@Service
public class PartGatewayImpl implements PartGateway {

    @Autowired
    private PartMapper partMapper;

    @JProfiler
    @Override
    public Boolean insert(PartEntity partEntity) {
        if (getByHelmet(partEntity.getHelmet()) != null) {
            throw new BizException(ManagementMsgCode.HELMET_REPEAT_TO_CREATE);
        }
        return partMapper.insert(ConvertorHelper.copyProperties(partEntity, PartDO.class)) == 1;
    }

    @JProfiler
    @Override
    public void insert(String helmet) {
        if (getByHelmet(helmet) != null) {
            return;
        }
        PartDO partDO = new PartDO();
        partDO.setHelmet(helmet);
        partMapper.insert(partDO);
    }

    @JProfiler
    @Override
    public Boolean delete(PartEntity partEntity) {
        LambdaQueryWrapper<PartDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PartDO::getTenantId, CommandContextHolder.getCommandContext().getTenantId())
                .eq(PartDO::getHelmet, partEntity.getHelmet());
        return partMapper.delete(queryWrapper) == 1;
    }

    @JProfiler
    @Override
    public Boolean update(PartEntity partEntity) {
        LambdaUpdateWrapper<PartDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(PartDO::getTenantId, CommandContextHolder.getCommandContext().getTenantId())
                .eq(PartDO::getHelmet, partEntity.getHelmet());
        return partMapper.update(ConvertorHelper.copyProperties(partEntity, PartDO.class), updateWrapper) == 1;
    }

    @JProfiler
    @Override
    public PartEntity getByHelmet(String helmet) {
        LambdaQueryWrapper<PartDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PartDO::getTenantId, CommandContextHolder.getCommandContext().getTenantId())
                .eq(PartDO::getHelmet, helmet);
        return ConvertorHelper.copyProperties(partMapper.selectOne(queryWrapper), PartEntity.class);
    }

    @Transactional
    @JProfiler
    @Override
    public void batchInsert(List<PartEntity> partEntities) {
        for (PartEntity partEntity : partEntities) {
            insert(partEntity);
        }
    }

}
