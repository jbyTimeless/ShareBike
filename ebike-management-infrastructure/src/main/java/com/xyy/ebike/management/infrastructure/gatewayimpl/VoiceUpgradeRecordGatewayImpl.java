package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.device.paas.api.EcuCommandApi;
import com.xyy.ebike.device.paas.api.dto.cmd.VoiceUpgradeCmd;
import com.xyy.ebike.device.paas.api.dto.co.CommandResult;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.enums.DeviceUpgradeStatusEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.VoiceUpgradeRecordEntity;
import com.xyy.ebike.management.domain.gateway.VoiceUpgradeRecordGateway;
import com.xyy.ebike.management.domain.query.TenantIdImeiQuery;
import com.xyy.ebike.management.domain.query.TenantIdJobIdQuery;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.VoiceUpgradeRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.VoiceUpgradeRecordMapper;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.redis.RedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2021/12/9 15:00
 */
@Service
@Slf4j
public class VoiceUpgradeRecordGatewayImpl implements VoiceUpgradeRecordGateway {

    @Resource
    private VoiceUpgradeRecordMapper voiceUpgradeRecordMapper;

    @Resource
    private EcuCommandApi ecuCommandApi;

    @Resource
    private RedisMapper redisMapper;

    private static final String VOICE_UPGRADE_PAYLOAD = "{\"type\":\"voiceUpgrade\"}";

    @JProfiler
    @Override
    public VoiceUpgradeRecordEntity getNoSucRecordsByImei(String imei) {
        VoiceUpgradeRecordDO voiceUpgradeRecordDO = voiceUpgradeRecordMapper.selectOne(new LambdaQueryWrapper<VoiceUpgradeRecordDO>()
                .eq(VoiceUpgradeRecordDO::getImei, imei)
                .notIn(VoiceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode()
                        , DeviceUpgradeStatusEnum.CANCELED.getCode()).last("limit 1")
        );
        return ConvertorHelper.copyProperties(voiceUpgradeRecordDO, VoiceUpgradeRecordEntity.class);
    }

    @JProfiler
    @Override
    public String voiceUpgrade(String imei, String url, String indexList, Integer type, Integer crc) {
        try{
            VoiceUpgradeCmd voiceUpgradeCmd = CommandContextHolder.genParam(VoiceUpgradeCmd.class);
            voiceUpgradeCmd.setAsync(true);
            voiceUpgradeCmd.setImei(imei);
            voiceUpgradeCmd.setUrl(url);
            String[] split = indexList.split(",|，");
            List<Integer> idxes = Arrays.stream(split).map(Integer::parseInt).collect(Collectors.toList());
            voiceUpgradeCmd.setIdx(idxes);
            voiceUpgradeCmd.setType(type);
            voiceUpgradeCmd.setCrc(crc);
            voiceUpgradeCmd.setPayload(VOICE_UPGRADE_PAYLOAD);
            log.info("voice upgrade args：{}",voiceUpgradeCmd);
            Result<CommandResult> commandResultResult = null;
            try {
                commandResultResult = ecuCommandApi.voiceUpgrade(voiceUpgradeCmd);
            }catch (Throwable e){
                log.error("voiceUpgrade feign call ecuCommand error:{}",e);
            }
            log.info("voice upgrade result：{}",voiceUpgradeCmd);
            return ResultHelper.getResultData(commandResultResult).getJobId();
        }catch (Exception e){
            return null;
        }

    }

    @Override
    public String voiceUpgrade(String imei, String url, String indexList, Integer type, Integer crc, String tenantId) {
        try{
            VoiceUpgradeCmd voiceUpgradeCmd = new VoiceUpgradeCmd();
            CommandContext commandContext = CommandContextHolder.getCommandContext();
            CommandContext commandContext1 = new CommandContext();
            commandContext1.setTenantId(tenantId);
            commandContext1.setPin(commandContext.getPin());
            commandContext1.setTraceId(commandContext.getTraceId());
            voiceUpgradeCmd.setCommandContext(commandContext1);
            voiceUpgradeCmd.setAsync(true);
            voiceUpgradeCmd.setImei(imei);
            voiceUpgradeCmd.setUrl(url);
            String[] split = indexList.split(",|，");
            List<Integer> idxes = Arrays.stream(split).map(Integer::parseInt).collect(Collectors.toList());
            voiceUpgradeCmd.setIdx(idxes);
            voiceUpgradeCmd.setType(type);
            voiceUpgradeCmd.setCrc(crc);
            voiceUpgradeCmd.setPayload(VOICE_UPGRADE_PAYLOAD);
            log.info("voice upgrade args：{}",voiceUpgradeCmd);
            Result<CommandResult> commandResultResult = null;
            try {
                commandResultResult = ecuCommandApi.voiceUpgrade(voiceUpgradeCmd);
            }catch (Throwable e){
                log.error("voiceUpgrade feign call ecuCommand error:{}",e);
            }
            log.info("voice upgrade result：{}",voiceUpgradeCmd);
            return ResultHelper.getResultData(commandResultResult).getJobId();
        }catch (Exception e){
            return null;
        }
    }

    @JProfiler
    @Override
    public Boolean updateRecords(VoiceUpgradeRecordEntity recordsEntity) {
        VoiceUpgradeRecordDO voiceUpgradeRecordDO = ConvertorHelper.copyProperties(recordsEntity, VoiceUpgradeRecordDO.class);
        int update = voiceUpgradeRecordMapper.updateById(voiceUpgradeRecordDO);
        return update > 0;
    }

    @JProfiler
    @Override
    public Boolean updateBatch(List<VoiceUpgradeRecordEntity> recordsEntityList){
        List<VoiceUpgradeRecordDO> recordDOList = ConvertorHelper.convert(recordsEntityList, VoiceUpgradeRecordDO.class);
        Integer updateBatch = voiceUpgradeRecordMapper.updateBatch(recordDOList);
        return updateBatch > 0;
    }

    @JProfiler
    @Override
    public VoiceUpgradeRecordEntity getRecordsByJobId(String jobId) {
        VoiceUpgradeRecordDO voiceUpgradeRecordDO = voiceUpgradeRecordMapper.selectOne(new LambdaQueryWrapper<VoiceUpgradeRecordDO>().eq(VoiceUpgradeRecordDO::getJobId, jobId));
        return ConvertorHelper.copyProperties(voiceUpgradeRecordDO, VoiceUpgradeRecordEntity.class);
    }

    @Override
    public void setJobIdBind(String jobId, Long id) {
        String key = ManagementRedisKey.VOICE_UPGRADE_JOB_ID.format(CommandContextHolder.getTenantId(), jobId);
        redisMapper.set(key,id.toString(),3L, TimeUnit.HOURS);
    }

    @Override
    public void setJobIdBind(String jobId, Long id,String tenantId) {
        String key = ManagementRedisKey.VOICE_UPGRADE_JOB_ID.format(tenantId, jobId);
        redisMapper.set(key,id.toString(),3L, TimeUnit.HOURS);
    }

    @Override
    public VoiceUpgradeRecordEntity getRecordByJobId(String jobId) {
        String key = ManagementRedisKey.VOICE_UPGRADE_JOB_ID.format(CommandContextHolder.getTenantId(), jobId);
        String s = redisMapper.get(key);
        if (StringUtils.isEmpty(s)){
            return null;
        }
        VoiceUpgradeRecordDO voiceUpgradeRecordDO = voiceUpgradeRecordMapper.selectById(Long.parseLong(s));
        return ConvertorHelper.copyProperties(voiceUpgradeRecordDO,VoiceUpgradeRecordEntity.class);
    }

    @JProfiler
    @Override
    public List<VoiceUpgradeRecordEntity> getNoUpgradeRecordList() {
        List<VoiceUpgradeRecordDO> doList = voiceUpgradeRecordMapper.selectList(new LambdaQueryWrapper<VoiceUpgradeRecordDO>()
                .notIn(VoiceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode()
                        ,DeviceUpgradeStatusEnum.CANCELED.getCode()));
        return ConvertorHelper.convert(doList, VoiceUpgradeRecordEntity.class);
    }

    @JProfiler
    @Override
    public List<String> getNotUpgradeImei() {
        List<VoiceUpgradeRecordDO> doList = voiceUpgradeRecordMapper.selectList(new LambdaQueryWrapper<VoiceUpgradeRecordDO>()
                .notIn(VoiceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode()
                        ,DeviceUpgradeStatusEnum.CANCELED.getCode()));
        return doList.stream().map(d -> d.getImei()).collect(Collectors.toList());
    }

    @JProfiler
    @Override
    public void updateStatusToCancelByImeiList(List<String> imeiList) {
        if (imeiList.size() > 0){
            for (String imei:imeiList) {
                voiceUpgradeRecordMapper.update(null,new LambdaUpdateWrapper<VoiceUpgradeRecordDO>()
                        .set(VoiceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.CANCELED.getCode())
                        .notIn(VoiceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode(),DeviceUpgradeStatusEnum.CANCELED.getCode())
                        .eq(VoiceUpgradeRecordDO::getImei,imei));
            }
        }
    }

    @JProfiler
    @Override
    public Boolean create(VoiceUpgradeRecordEntity entity) {
        int count = voiceUpgradeRecordMapper.insert(ConvertorHelper.copyProperties(entity, VoiceUpgradeRecordDO.class));
        return count > 0;
    }

    @Override
    public Boolean create(List<VoiceUpgradeRecordEntity> list) {
        List<VoiceUpgradeRecordDO> convert = ConvertorHelper.convert(list, VoiceUpgradeRecordDO.class);
        Integer count = voiceUpgradeRecordMapper.insertBatchSomeColumn(convert);
        return count>0;
    }

    @JProfiler
    @Override
    public List<String> getImeiList() {
        List<VoiceUpgradeRecordDO> doList = voiceUpgradeRecordMapper.selectList(null);
        return doList.stream().map(d -> d.getImei()).collect(Collectors.toList());
    }

    @JProfiler
    @Override
    public PageDTO<VoiceUpgradeRecordEntity> pageList(Integer pageNum, Integer pageSize, Long configId) {
        Page page = new Page(pageNum,pageSize);
        Page<VoiceUpgradeRecordDO> doPage = voiceUpgradeRecordMapper.selectPage(page,new LambdaQueryWrapper<VoiceUpgradeRecordDO>().
                eq(VoiceUpgradeRecordDO::getConfigId,configId));
        return ConvertorHelper.convert(doPage, VoiceUpgradeRecordEntity.class);
    }

    @JProfiler
    @Override
    public List<VoiceUpgradeRecordEntity> getNoUpgradeRecordListByConfigId(Long configId) {
        List<VoiceUpgradeRecordDO> doList = voiceUpgradeRecordMapper.selectList(new LambdaQueryWrapper<VoiceUpgradeRecordDO>()
                .eq(VoiceUpgradeRecordDO::getConfigId,configId)
                .notIn(VoiceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode()
                        ,DeviceUpgradeStatusEnum.CANCELED.getCode()));
        return ConvertorHelper.convert(doList, VoiceUpgradeRecordEntity.class);
    }

    @Override
    public List<VoiceUpgradeRecordEntity> getNoSucRecordsByImeiTenantId(List<TenantIdImeiQuery> tenantIdImeiQueries) {
        List<VoiceUpgradeRecordDO> list = voiceUpgradeRecordMapper.getNoSucRecordsByImeiTenantId(tenantIdImeiQueries);
        return ConvertorHelper.convert(list,VoiceUpgradeRecordEntity.class);
    }

    @Override
    public List<VoiceUpgradeRecordEntity> getRecordsByJobIdTenantId(List<TenantIdJobIdQuery> tenantIdImeiQueries) {
        String[] keys = tenantIdImeiQueries.stream().map(n -> ManagementRedisKey.VOICE_UPGRADE_JOB_ID.format(n.getTenantId(), n.getJobId())).toArray(String[]::new);
        List<String> ids = redisMapper.mGet(keys);
        if (CollectionUtils.isEmpty(ids)){
            return null;
        }
        HashMap<Long, String> jobIdMap = new HashMap<>(8);
        for (int i = 0; i < ids.size(); i++) {
            if (ids.get(i) != null){
                jobIdMap.put(Long.parseLong(ids.get(i)),tenantIdImeiQueries.get(i).getJobId());
            }
        }
        if (CollectionUtils.isEmpty(jobIdMap.keySet())) {
            return null;
        }
        List<VoiceUpgradeRecordDO> voiceUpgradeRecordDO = voiceUpgradeRecordMapper.selectByIdsIgnoreTenantId(jobIdMap.keySet());
        return ConvertorHelper.convert(voiceUpgradeRecordDO,n -> {
            VoiceUpgradeRecordEntity copy = ConvertorHelper.copyProperties(n, VoiceUpgradeRecordEntity.class);
            copy.setJobId(jobIdMap.get(n.getId()));
            return copy;
        });
    }

    @Override
    public void updateRecordsByIdIgnoreTenantId(List<VoiceUpgradeRecordEntity> collect) {
        voiceUpgradeRecordMapper.updateBatch(ConvertorHelper.convert(collect,VoiceUpgradeRecordDO.class));
    }

}
