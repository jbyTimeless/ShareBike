package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.device.paas.api.EcuCommandApi;
import com.xyy.ebike.device.paas.api.dto.cmd.InnerFenceCmd;
import com.xyy.ebike.device.paas.api.dto.cmd.InnerParamCmd;
import com.xyy.ebike.device.paas.api.dto.co.CommandResult;
import com.xyy.ebike.management.common.enums.DeviceUpgradeStatusEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.GfenceUpgradeRecordEntity;
import com.xyy.ebike.management.domain.gateway.GfenceUpgradeRecordGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.GfenceUpgradeRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.GfenceUpgradeRecordMapper;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2021/12/13 15:46
 */
@Service
@Slf4j
public class GfenceUpgradeRecordGatewayImpl implements GfenceUpgradeRecordGateway {

    @Resource
    private EcuCommandApi ecuCommandApi;

    @Resource
    private GfenceUpgradeRecordMapper recordMapper;

    @Resource
    private GfenceUpgradeRecordMapper gfenceUpgradeRecordsMapper;

    private static final String FENCE_VERSION_UPGRADE_PAYLOAD = "{\"type\":\"fenceVersionUpgrade\"}";

    private static final String FENCE_ENABLE_UPGRADE_PAYLOAD = "{\"type\":\"fenceEnableUpgrade\"}";

    @JProfiler
    @Override
    public Boolean create(GfenceUpgradeRecordEntity entity) {
        int count = gfenceUpgradeRecordsMapper.insert(ConvertorHelper.copyProperties(entity, GfenceUpgradeRecordDO.class));
        return count > 0;
    }

    @JProfiler
    @Override
    public Boolean updateById(GfenceUpgradeRecordEntity recordEntity) {
        GfenceUpgradeRecordDO recordDO = ConvertorHelper.copyProperties(recordEntity, GfenceUpgradeRecordDO.class);
        int update = recordMapper.updateById(recordDO);
        return update > 0;
    }

    @JProfiler
    @Override
    public Boolean insertBatch(List<GfenceUpgradeRecordEntity> recordEntityList){
        if (StringUtils.isEmpty(recordEntityList)){
            return false;
        }
        List<GfenceUpgradeRecordDO> recordDOList = ConvertorHelper.convert(recordEntityList, GfenceUpgradeRecordDO.class);
        Integer updateBatch = recordMapper.insertBatchSomeColumn(recordDOList);
        return updateBatch > 0;
    }

    @JProfiler
    @Override
    public GfenceUpgradeRecordEntity getRecordByJobId(String jobId) {
        GfenceUpgradeRecordDO recordDO = recordMapper.selectOne(new LambdaQueryWrapper<GfenceUpgradeRecordDO>().eq(GfenceUpgradeRecordDO::getJobId, jobId));
        return ConvertorHelper.copyProperties(recordDO, GfenceUpgradeRecordEntity.class);
    }

    @JProfiler
    @Override
    public GfenceUpgradeRecordEntity getNoSucRecordByImei(String imei) {
        GfenceUpgradeRecordDO recordDO = recordMapper.selectOne(new LambdaQueryWrapper<GfenceUpgradeRecordDO>().eq(GfenceUpgradeRecordDO::getImei, imei)
                .notIn(GfenceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode(), DeviceUpgradeStatusEnum.CANCELED.getCode())
                .orderByDesc(GfenceUpgradeRecordDO::getCreatedAt).last("limit 1"));
        return ConvertorHelper.copyProperties(recordDO, GfenceUpgradeRecordEntity.class);
    }

    @JProfiler
    @Override
    public String upgradeFence(String imei, String url, Integer crc, Boolean izFenceEnable) {
        try {
            InnerFenceCmd innerFenceCmd = CommandContextHolder.genParam(InnerFenceCmd.class);
            innerFenceCmd.setAsync(true);
            innerFenceCmd.setImei(imei);
            innerFenceCmd.setUrl(url);
            innerFenceCmd.setCrc(crc);
            innerFenceCmd.setIsFenceEnable(izFenceEnable ? 1 : 0);
            innerFenceCmd.setPayload(FENCE_VERSION_UPGRADE_PAYLOAD);
            log.info("更新围栏版本 入参:{}",innerFenceCmd);
            Result<CommandResult> commandResultResult = null;
            try {
                commandResultResult = ecuCommandApi.updateInnerFence(innerFenceCmd);
            }catch (Throwable e){
                log.error("gfenceUpgrade feign call ecuCommand error:{}",e);
            }
            log.info("更新围栏版本 返回:{}",commandResultResult);
            return ResultHelper.getResultData(commandResultResult).getJobId();
        }catch (Exception e) {
            return null;
        }

    }

    @JProfiler
    @Override
    public String upgradeFenceEnable(String imei,Boolean izFenceEnable) {
        try{
            InnerParamCmd innerParamCmd = CommandContextHolder.genParam(InnerParamCmd.class);
            innerParamCmd.setAsync(true);
            innerParamCmd.setImei(imei);
            innerParamCmd.setIsFenceEnable(izFenceEnable ? 1 : 0);
            innerParamCmd.setPayload(FENCE_ENABLE_UPGRADE_PAYLOAD);
            log.info("更新围栏使能 入参:{}",innerParamCmd);
            Result<CommandResult> commandResultResult = null;
            try {
                commandResultResult = ecuCommandApi.setInnerParam(innerParamCmd);
            }catch (Throwable e){
                log.error("gfenceUpgrade feign call ecuCommand error:{}",e);
            }
            log.info("更新围栏使能 返回:{}",commandResultResult);
            return ResultHelper.getResultData(commandResultResult).getJobId();
        }catch (Exception e){
            return null;
        }

    }
}
