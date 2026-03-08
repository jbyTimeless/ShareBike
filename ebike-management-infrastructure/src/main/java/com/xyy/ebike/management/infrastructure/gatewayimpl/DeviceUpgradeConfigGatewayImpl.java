package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.domain.entity.DeviceUpgradeConfigEntity;
import com.xyy.ebike.management.domain.gateway.DeviceUpgradeConfigGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BaseDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.DeviceUpgradeConfigDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.DeviceUpgradeConfigMapper;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/7 10:11
 */
@Service
public class DeviceUpgradeConfigGatewayImpl implements DeviceUpgradeConfigGateway {

    @Resource
    private DeviceUpgradeConfigMapper deviceUpgradeConfigMapper;

    @JProfiler
    @Override
    public DeviceUpgradeConfigEntity creat(DeviceUpgradeConfigEntity entity) {
        DeviceUpgradeConfigDO configDO = ConvertorHelper.copyProperties(entity, DeviceUpgradeConfigDO.class);
        int count = deviceUpgradeConfigMapper.insert(configDO);
        return ConvertorHelper.copyProperties(configDO, DeviceUpgradeConfigEntity.class);
    }

    @JProfiler
    @Override
    public DeviceUpgradeConfigEntity getConfigById(Long configId) {
        DeviceUpgradeConfigDO deviceUpgradeConfigDO = deviceUpgradeConfigMapper.selectById(configId);
        return ConvertorHelper.copyProperties(deviceUpgradeConfigDO, DeviceUpgradeConfigEntity.class);
    }

    @JProfiler
    @Override
    public List<DeviceUpgradeConfigEntity> getConfigList(List<Long> configIds){
        List<DeviceUpgradeConfigDO> deviceUpgradeConfigDOS = deviceUpgradeConfigMapper.selectBatchIds(configIds);
        return ConvertorHelper.convert(deviceUpgradeConfigDOS, DeviceUpgradeConfigEntity.class);
    }

    @JProfiler
    @Override
    public Boolean stopOrRecoverUpgrade(Long id) {
        DeviceUpgradeConfigDO configDO = deviceUpgradeConfigMapper.selectById(id);
        if (Objects.isNull(configDO)){
            throw new BizException(ManagementMsgCode.TASK_NOT_EXISTS);
        }
        configDO.setIzUpgradeSwitch(!configDO.getIzUpgradeSwitch());
        int count = deviceUpgradeConfigMapper.updateById(configDO);
        return count > 0;
    }

    @Override
    public List<DeviceUpgradeConfigEntity> getConfigByIdListIgnoreTenantId(List<Long> configIdList) {
        List<DeviceUpgradeConfigDO> list =  deviceUpgradeConfigMapper.getConfigByIdListIgnoreTenantId(configIdList);
        return ConvertorHelper.convert(list,DeviceUpgradeConfigEntity.class);
    }


    @JProfiler
    @Override
    public PageDTO<DeviceUpgradeConfigEntity> getPageList(Integer pageNum, Integer pageSiz) {
        Page page = new Page(pageNum,pageSiz);
        Page<DeviceUpgradeConfigDO> doPage = deviceUpgradeConfigMapper.selectPage(page,new LambdaQueryWrapper<DeviceUpgradeConfigDO>().orderByDesc(BaseDO::getCreatedAt));
        return ConvertorHelper.convert(doPage, DeviceUpgradeConfigEntity.class);
    }
}
