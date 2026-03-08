package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.CommandContextHolder;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.device.paas.api.EcuCommandApi;
import com.xyy.ebike.device.paas.api.dto.cmd.DeviceUpgradeCmd;
import com.xyy.ebike.device.paas.api.dto.co.CommandResult;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.enums.DeviceUpgradeStatusEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.DeviceUpgradeRecordEntity;
import com.xyy.ebike.management.domain.gateway.DeviceUpgradeRecordGateway;
import com.xyy.ebike.management.domain.query.TenantIdImeiQuery;
import com.xyy.ebike.management.domain.query.TenantIdJobIdQuery;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.DeviceUpgradeRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.DeviceUpgradeRecordMapper;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.redis.RedisMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/7 10:12
 */
@Service
@Slf4j
public class DeviceUpgradeRecordGatewayImpl implements DeviceUpgradeRecordGateway {

    @Autowired
    private DeviceUpgradeRecordMapper deviceUpgradeRecordMapper;

    @Autowired
    private RedisMapper redisMapper;

    @Resource
    private EcuCommandApi ecuCommandApi;

    private static final String DEVICE_UPGRADE_PAYLOAD = "{\"type\":\"deviceUpgrade\"}";

    @JProfiler
    @Override
    public Boolean create(DeviceUpgradeRecordEntity entity) {
        int count = deviceUpgradeRecordMapper.insert(ConvertorHelper.copyProperties(entity, DeviceUpgradeRecordDO.class));
        return count > 0;
    }

    @Override
    public Boolean create(List<DeviceUpgradeRecordEntity> list) {
        List<DeviceUpgradeRecordDO> convert = ConvertorHelper.convert(list, DeviceUpgradeRecordDO.class);
        Integer count = deviceUpgradeRecordMapper.insertBatchSomeColumn(convert);
        return count>0;
    }

    @JProfiler
    @Override
    public DeviceUpgradeRecordEntity getNoSucRecordsByImei(String imei){
        DeviceUpgradeRecordDO deviceUpgradeRecordDO = deviceUpgradeRecordMapper.selectOne(
                new LambdaQueryWrapper<DeviceUpgradeRecordDO>()
                        .eq(DeviceUpgradeRecordDO::getImei, imei)
                        .notIn(DeviceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode()
                                ,DeviceUpgradeStatusEnum.CANCELED.getCode())
        );
        return ConvertorHelper.copyProperties(deviceUpgradeRecordDO, DeviceUpgradeRecordEntity.class);
    }


    @JProfiler
    @Override
    public String deviceUpgrade(String imei, String url, Integer crc, Long version) {
        try{
            DeviceUpgradeCmd deviceUpgradeCmd = CommandContextHolder.genParam(DeviceUpgradeCmd.class);
            deviceUpgradeCmd.setAsync(true);
            deviceUpgradeCmd.setImei(imei);
            deviceUpgradeCmd.setUrl(url);
            deviceUpgradeCmd.setCrc(crc);
            deviceUpgradeCmd.setPayload(DEVICE_UPGRADE_PAYLOAD);
            log.info("device upgrade args:{}",deviceUpgradeCmd);
            Result<CommandResult> commandResultResult = null;
            try {
                commandResultResult = ecuCommandApi.deviceUpgrade(deviceUpgradeCmd);
            }catch (Throwable e){
                log.error("deviceUpgrade feign call ecuCommand error:{}",e);
            }
            log.info("device upgrade result:{}",commandResultResult);
            return ResultHelper.getResultData(commandResultResult).getJobId();
        }catch (Exception e){
            return null;
        }

    }

    @JProfiler
    @Override
    public String deviceUpgrade(String imei, String url, Integer crc, Long version,String tenantId) {
        try{
            DeviceUpgradeCmd deviceUpgradeCmd = CommandContextHolder.genParam(DeviceUpgradeCmd.class);
            CommandContext commandContext = CommandContextHolder.getCommandContext();
            CommandContext commandContext1 = new CommandContext();
            commandContext1.setTenantId(tenantId);
            commandContext1.setPin(commandContext.getPin());
            commandContext1.setTraceId(commandContext.getTraceId());
            deviceUpgradeCmd.setCommandContext(commandContext1);
            deviceUpgradeCmd.setAsync(true);
            deviceUpgradeCmd.setImei(imei);
            deviceUpgradeCmd.setUrl(url);
            deviceUpgradeCmd.setCrc(crc);
            deviceUpgradeCmd.setPayload(DEVICE_UPGRADE_PAYLOAD);
            log.info("device upgrade args:{}",deviceUpgradeCmd);
            Result<CommandResult> commandResultResult = null;
            try {
                commandResultResult = ecuCommandApi.deviceUpgrade(deviceUpgradeCmd);
            }catch (Throwable e){
                log.error("deviceUpgrade feign call ecuCommand error:{}",e);
            }
            log.info("device upgrade result:{}",commandResultResult);
            return ResultHelper.getResultData(commandResultResult).getJobId();
        }catch (Exception e){
            return null;
        }

    }

    @JProfiler
    @Override
    public List<DeviceUpgradeRecordEntity> getNoUpgradeRecordList(){
        List<DeviceUpgradeRecordDO> doList = deviceUpgradeRecordMapper.selectList(new LambdaQueryWrapper<DeviceUpgradeRecordDO>()
                .notIn(DeviceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode()
                        ,DeviceUpgradeStatusEnum.CANCELED.getCode()));
        return ConvertorHelper.convert(doList, DeviceUpgradeRecordEntity.class);
    }

    @JProfiler
    @Override
    public List<DeviceUpgradeRecordEntity> getNoUpgradeRecordListByConfigId(Long configId) {
        List<DeviceUpgradeRecordDO> doList = deviceUpgradeRecordMapper.selectList(new LambdaQueryWrapper<DeviceUpgradeRecordDO>()
                .eq(DeviceUpgradeRecordDO::getConfigId,configId)
                .notIn(DeviceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode()
                        ,DeviceUpgradeStatusEnum.CANCELED.getCode()));
        return ConvertorHelper.convert(doList, DeviceUpgradeRecordEntity.class);
    }


    @JProfiler
    @Override
    public List<String> getNotUpgradeImei() {
        List<DeviceUpgradeRecordDO> doList = deviceUpgradeRecordMapper.selectList(new LambdaQueryWrapper<DeviceUpgradeRecordDO>()
                .notIn(DeviceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode()
                        ,DeviceUpgradeStatusEnum.CANCELED.getCode()));
        return doList.stream().map(d -> d.getImei()).collect(Collectors.toList());
    }

    @JProfiler
    @Override
    public void updateStatusToCancelByImeiList(List<String> imeiList) {
        if (imeiList.size() > 0){
            for (String imei:imeiList) {
                deviceUpgradeRecordMapper.update(null,new LambdaUpdateWrapper<DeviceUpgradeRecordDO>()
                        .set(DeviceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.CANCELED.getCode())
                        .notIn(DeviceUpgradeRecordDO::getStatus, DeviceUpgradeStatusEnum.SUCCESS.getCode(),DeviceUpgradeStatusEnum.CANCELED.getCode())
                        .eq(DeviceUpgradeRecordDO::getImei,imei));
            }
        }
    }

    @JProfiler
    @Override
    public Boolean updateRecords(DeviceUpgradeRecordEntity recordsEntity){
        DeviceUpgradeRecordDO deviceUpgradeRecordDO = ConvertorHelper.copyProperties(recordsEntity, DeviceUpgradeRecordDO.class);
        int updateById = deviceUpgradeRecordMapper.updateById(deviceUpgradeRecordDO);
        return updateById > 0;
    }

    @JProfiler
    @Override
    public Boolean updateBatch(List<DeviceUpgradeRecordEntity> recordsEntityList){
        List<DeviceUpgradeRecordDO> recordDOList = ConvertorHelper.convert(recordsEntityList, DeviceUpgradeRecordDO.class);
        Integer integer = deviceUpgradeRecordMapper.updateBatch(recordDOList);
        return integer > 0;
    }

    @JProfiler
    @Override
    public Boolean updateStatusBatch(List<Long> ids,Integer status){
        int update = deviceUpgradeRecordMapper.update(null, new LambdaUpdateWrapper<DeviceUpgradeRecordDO>()
                .in(DeviceUpgradeRecordDO::getId, ids).set(DeviceUpgradeRecordDO::getStatus, status));
        return update > 0;
    }

    @Override
    public void setJobIdBind(String jobId, Long id) {
        String key = ManagementRedisKey.DEVICE_UPGRADE_JOB_ID.format(CommandContextHolder.getTenantId(), jobId);
        redisMapper.set(key,id.toString(),3L, TimeUnit.HOURS);
    }

    @Override
    public void setJobIdBind(String jobId, Long id, String tenantId) {
        String key = ManagementRedisKey.DEVICE_UPGRADE_JOB_ID.format(tenantId, jobId);
        redisMapper.set(key,id.toString(),3L, TimeUnit.HOURS);
    }

    @Override
    public DeviceUpgradeRecordEntity getRecordByJobId(String jobId) {
        String key = ManagementRedisKey.DEVICE_UPGRADE_JOB_ID.format(CommandContextHolder.getTenantId(), jobId);
        String s = redisMapper.get(key);
        if (StringUtils.isEmpty(s)){
            return null;
        }
        DeviceUpgradeRecordDO deviceUpgradeRecordDO = deviceUpgradeRecordMapper.selectById(Long.parseLong(s));
        return ConvertorHelper.copyProperties(deviceUpgradeRecordDO,DeviceUpgradeRecordEntity.class);
    }

    @JProfiler
    @Override
    public PageDTO<DeviceUpgradeRecordEntity> getRecordPageList(Integer pageNum, Integer pageSize, Long configId) {
        Page page = new Page(pageNum,pageSize);
        Page<DeviceUpgradeRecordDO> doPage = deviceUpgradeRecordMapper.selectPage(page,
                new LambdaQueryWrapper<DeviceUpgradeRecordDO>().eq(DeviceUpgradeRecordDO::getConfigId,configId));
        return ConvertorHelper.convert(doPage, DeviceUpgradeRecordEntity.class);
    }

    @JProfiler
    @Override
    public DeviceUpgradeRecordEntity getRecordsByJobId(String jobId){
        DeviceUpgradeRecordDO deviceUpgradeRecordDO = deviceUpgradeRecordMapper.selectOne(new LambdaQueryWrapper<DeviceUpgradeRecordDO>().eq(DeviceUpgradeRecordDO::getJobId, jobId));
        return ConvertorHelper.copyProperties(deviceUpgradeRecordDO, DeviceUpgradeRecordEntity.class);
    }

    @Override
    public List<DeviceUpgradeRecordEntity> getNoSucRecordsByImeiTenantId(List<TenantIdImeiQuery> tenantIdImeiQueries) {
        List<DeviceUpgradeRecordDO> list = deviceUpgradeRecordMapper.getNoSucRecordsByImeiTenantId(tenantIdImeiQueries);
        return ConvertorHelper.convert(list,DeviceUpgradeRecordEntity.class);
    }

    @Override
    public void updateRecordsByIdIgnoreTenantId(List<DeviceUpgradeRecordEntity> updateRecords) {
        List<DeviceUpgradeRecordDO> convert = ConvertorHelper.convert(updateRecords, DeviceUpgradeRecordDO.class);
        deviceUpgradeRecordMapper.updateBatch(convert);
    }

    @Override
    public List<DeviceUpgradeRecordEntity> getRecordsByJobIdTenantId(List<TenantIdJobIdQuery> tenantIdImeiQueries) {
        String[] keys = tenantIdImeiQueries.stream().map(n -> ManagementRedisKey.DEVICE_UPGRADE_JOB_ID.format(n.getTenantId(), n.getJobId())).toArray(String[]::new);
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
        List<DeviceUpgradeRecordDO> deviceUpgradeRecordDOList = deviceUpgradeRecordMapper.selectByIdsIgnoreTenantId(jobIdMap.keySet());
        return ConvertorHelper.convert(deviceUpgradeRecordDOList,n -> {
            DeviceUpgradeRecordEntity copy = ConvertorHelper.copyProperties(n, DeviceUpgradeRecordEntity.class);
            copy.setJobId(jobIdMap.get(n.getId()));
            return copy;
        });
    }
}
