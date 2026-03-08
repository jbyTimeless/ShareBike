package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.domain.entity.BusinessAssetsEntity;
import com.xyy.ebike.management.domain.gateway.BusinessAssetsGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BusinessAssetsDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.BusinessAssetsMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author wxd
 * @date 2022-07-22 16:33
 */
@Service
public class BusinessAssetsGatewayImpl implements BusinessAssetsGateway {

    @Resource
    private BusinessAssetsMapper businessAssetsMapper;

    @JProfiler
    @Override
    public BusinessAssetsEntity info(String tenantId) {
        LambdaQueryWrapper<BusinessAssetsDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BusinessAssetsDO::getAgentId,tenantId);
        wrapper.last("limit 1");
        return ConvertorHelper.copyProperties(businessAssetsMapper.selectOne(wrapper),BusinessAssetsEntity.class);
    }
}
