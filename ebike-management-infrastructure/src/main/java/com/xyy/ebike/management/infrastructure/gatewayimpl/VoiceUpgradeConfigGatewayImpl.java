package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.domain.entity.VoiceUpgradeConfigEntity;
import com.xyy.ebike.management.domain.gateway.VoiceUpgradeConfigGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BaseDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.VoiceUpgradeConfigDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.VoiceUpgradeConfigMapper;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * @author liu'jia'qing
 * @description
 * @date 2021/12/9 15:00
 */
@Service
public class VoiceUpgradeConfigGatewayImpl implements VoiceUpgradeConfigGateway {

    @Resource
    private VoiceUpgradeConfigMapper voiceUpgradeConfigMapper;
    @JProfiler
    @Override
    public VoiceUpgradeConfigEntity getConfigById(Long configId) {
        VoiceUpgradeConfigDO voiceUpgradeConfigDO = voiceUpgradeConfigMapper.selectById(configId);
        return ConvertorHelper.copyProperties(voiceUpgradeConfigDO, VoiceUpgradeConfigEntity.class);
    }

    @JProfiler
    @Override
    public List<VoiceUpgradeConfigEntity> getConfigList(List<Long> configIds) {
        List<VoiceUpgradeConfigDO> voiceUpgradeConfigDOS = voiceUpgradeConfigMapper.selectBatchIds(configIds);
        return ConvertorHelper.convert(voiceUpgradeConfigDOS, VoiceUpgradeConfigEntity.class);
    }

    @JProfiler
    @Override
    public VoiceUpgradeConfigEntity creat(VoiceUpgradeConfigEntity entity) {
        VoiceUpgradeConfigDO configDO = ConvertorHelper.copyProperties(entity, VoiceUpgradeConfigDO.class);
        voiceUpgradeConfigMapper.insert(configDO);
        return ConvertorHelper.copyProperties(configDO, VoiceUpgradeConfigEntity.class);
    }

    @JProfiler
    @Override
    public PageDTO<VoiceUpgradeConfigEntity> pageList(Integer pageNum, Integer pageSize) {
        Page page = new Page(pageNum, pageSize);
        Page<VoiceUpgradeConfigDO> doPage = voiceUpgradeConfigMapper.selectPage(page,new LambdaQueryWrapper<VoiceUpgradeConfigDO>().orderByDesc(BaseDO::getCreatedAt));
        return ConvertorHelper.convert(doPage, VoiceUpgradeConfigEntity.class);
    }

    @JProfiler
    @Override
    public Boolean stopOrRecoverUpgrade(Long id) {
        VoiceUpgradeConfigDO configDO = voiceUpgradeConfigMapper.selectById(id);
        if (Objects.isNull(configDO)){
            throw new BizException(ManagementMsgCode.TASK_NOT_EXISTS);
        }
        configDO.setIzUpgradeSwitch(!configDO.getIzUpgradeSwitch());
        int count = voiceUpgradeConfigMapper.updateById(configDO);
        return count > 0;
    }

    @Override
    public List<VoiceUpgradeConfigEntity> getConfigByIdListIgnoreTenantId(List<Long> configIdList) {
        List<VoiceUpgradeConfigDO> list =  voiceUpgradeConfigMapper.getConfigByIdListIgnoreTenantId(configIdList);
        return ConvertorHelper.convert(list,VoiceUpgradeConfigEntity.class);
    }

}
