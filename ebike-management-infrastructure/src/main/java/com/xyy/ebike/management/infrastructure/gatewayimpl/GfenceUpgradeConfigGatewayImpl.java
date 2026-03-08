package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.ebike.fence.api.ServiceAreaApi;
import com.xyy.ebike.fence.api.dto.packing.FenceCO;
import com.xyy.ebike.fence.api.dto.packing.IdCmd;
import com.xyy.ebike.fence.api.dto.packing.IdsCmd;
import com.xyy.ebike.fence.api.dto.packing.ServiceAreaCO;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.GfenceUpgradeConfigEntity;
import com.xyy.ebike.management.domain.gateway.GfenceUpgradeConfigGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.GfenceUpgradeConfigDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.GfenceUpgradeConfigMapper;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2021/12/13 15:46
 */
@Service
@Slf4j
public class GfenceUpgradeConfigGatewayImpl implements GfenceUpgradeConfigGateway {

    @Resource
    private GfenceUpgradeConfigMapper configsMapper;

    @Resource
    private ServiceAreaApi serviceAreaApi;

    @JProfiler
    @Override
    public List<GfenceUpgradeConfigEntity> getAllConfig() {
        List<GfenceUpgradeConfigDO> upgradeConfigDOS = configsMapper.selectList(new LambdaQueryWrapper<>());
        if (StringUtils.isEmpty(upgradeConfigDOS)){
            return null;
        }
        List<Long> serviceIds = upgradeConfigDOS.stream().map(GfenceUpgradeConfigDO::getServiceId).distinct().collect(Collectors.toList());
        IdsCmd idsCmd = CommandContextHolder.genParam(IdsCmd.class);
        log.info("gfenceUpgrade serviceIds:{}",serviceIds);
        idsCmd.setIds(serviceIds);
        List<ServiceAreaCO> serviceList = null;
        try {
            serviceList = ResultHelper.getResultData(serviceAreaApi.getServiceAreaByIds(idsCmd));
        }catch (Throwable e){
            log.error("gfenceUpgrade feign call serviceArea error:{}",e);
        }
        Map<Long, ServiceAreaCO> map = serviceList.stream().collect(Collectors.toMap(FenceCO::getId, v -> v, (v1, v2) -> v1));
        List<GfenceUpgradeConfigEntity> configEntityList = upgradeConfigDOS.stream().filter(n -> map.get(n.getServiceId()) != null).map(n -> {
            GfenceUpgradeConfigEntity gfenceUpgradeConfigEntity = ConvertorHelper.copyProperties(n, GfenceUpgradeConfigEntity.class);
            gfenceUpgradeConfigEntity.setServiceVersion(map.get(n.getServiceId()).getDataVersion());
            gfenceUpgradeConfigEntity.setPointList(map.get(n.getServiceId()).getPointList());
            return gfenceUpgradeConfigEntity;
        }).collect(Collectors.toList());
        log.info("gfenceUpgrade configEntityList:{}",configEntityList);
        return configEntityList;
    }

    @JProfiler
    @Override
    public GfenceUpgradeConfigEntity getConfigById(Long id) {
        GfenceUpgradeConfigDO configDO = configsMapper.selectById(id);
        return getAllConfigWithRpc(configDO);
    }

    @JProfiler
    @Override
    public GfenceUpgradeConfigEntity getConfigByServiceId(Long serviceId) {
        GfenceUpgradeConfigDO configDO = configsMapper.selectOne(new LambdaQueryWrapper<GfenceUpgradeConfigDO>()
                .eq(GfenceUpgradeConfigDO::getServiceId,serviceId)
                .orderBy(true,false, GfenceUpgradeConfigDO::getUpdatedAt)
                .last("limit 1")
        );
        return getAllConfigWithRpc(configDO);
    }

    @Override
    public GfenceUpgradeConfigEntity getByServiceId(Long serviceId) {
        GfenceUpgradeConfigDO configDO = configsMapper.selectOne(new LambdaQueryWrapper<GfenceUpgradeConfigDO>()
                .eq(GfenceUpgradeConfigDO::getServiceId,serviceId)
                .orderBy(true,false, GfenceUpgradeConfigDO::getUpdatedAt)
                .last("limit 1")
        );
        return ConvertorHelper.copyProperties(configDO,GfenceUpgradeConfigEntity.class);
    }


    private GfenceUpgradeConfigEntity getAllConfigWithRpc(GfenceUpgradeConfigDO configDO){
        if (configDO == null){
            return null;
        }
        IdCmd idsCmd = CommandContextHolder.genParam(IdCmd.class);
        idsCmd.setId(configDO.getServiceId());
        ServiceAreaCO service = new ServiceAreaCO();
        try {
            service = ResultHelper.getResultData(serviceAreaApi.getServiceAreaById(idsCmd));
        }catch (Throwable e){
            log.error("gfenceUpgrade feign call serviceArea error:{}",e);
        }
        GfenceUpgradeConfigEntity gfenceUpgradeConfigEntity = ConvertorHelper.copyProperties(configDO, GfenceUpgradeConfigEntity.class);
        gfenceUpgradeConfigEntity.setServiceVersion(service.getDataVersion());
        gfenceUpgradeConfigEntity.setPointList(service.getPointList());
        return gfenceUpgradeConfigEntity;
    }

    @JProfiler
    @Override
    public GfenceUpgradeConfigEntity create(GfenceUpgradeConfigEntity entity) {
        GfenceUpgradeConfigDO configDO = ConvertorHelper.copyProperties(entity,GfenceUpgradeConfigDO.class);
        configsMapper.insert(configDO);
        return ConvertorHelper.copyProperties(configDO,GfenceUpgradeConfigEntity.class);
    }

    @JProfiler
    @Override
    public Boolean updateById(GfenceUpgradeConfigEntity entity) {
        GfenceUpgradeConfigDO configDO = ConvertorHelper.copyProperties(entity,GfenceUpgradeConfigDO.class);
        int update = configsMapper.updateById(configDO);
        return update > 0;
    }


    @JProfiler
    @Override
    public void delete(Long id) {
        configsMapper.deleteById(id);
    }
}
