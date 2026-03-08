package com.xyy.ebike.management.app.impl;

import com.google.common.collect.Lists;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.VoiceUpgradeCo;
import com.xyy.ebike.management.api.clientobject.VoiceUpgradeRecordCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.VoiceUpgradePageQuery;
import com.xyy.ebike.management.api.query.VoiceUpgradeRecodePageQuery;
import com.xyy.ebike.management.app.VoiceUpgradeService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.DeviceUpgradeSendCmdStatusEnum;
import com.xyy.ebike.management.common.enums.DeviceUpgradeStatusEnum;
import com.xyy.ebike.management.common.enums.VoiceUpgradeModeEnum;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.VoiceUpgradeConfigEntity;
import com.xyy.ebike.management.domain.entity.VoiceUpgradeRecordEntity;
import com.xyy.ebike.management.domain.gateway.DeviceGateway;
import com.xyy.ebike.management.domain.gateway.VoiceUpgradeConfigGateway;
import com.xyy.ebike.management.domain.gateway.VoiceUpgradeRecordGateway;
import com.xyy.ebike.management.domain.query.TenantIdImeiQuery;
import com.xyy.ebike.management.domain.query.TenantIdJobIdQuery;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description
 * @date 2021/12/9 15:03
 */
@Service
@Slf4j
public class VoiceUpgradeServiceImpl implements VoiceUpgradeService {

    @Resource
    private VoiceUpgradeRecordGateway voiceUpgradeRecordGateway;

    @Resource
    private VoiceUpgradeConfigGateway voiceUpgradeConfigGateway;

    @Resource
    private DeviceGateway deviceGateway;

    @Resource(name = "upgradeExecutor")
    private Executor upgradeExecutor;

    @JProfiler
    @Override
    public void voiceUpgradeLogin(DeviceUpgradeLoginCmd cmd) {
        log.info("voice upgrade,device login:{}", cmd);
        // 1、查询记录表中是否存在该记录
        VoiceUpgradeRecordEntity recordEntity = voiceUpgradeRecordGateway.getNoSucRecordsByImei(cmd.getImei());
        if (recordEntity != null) {// 2、查询config表组装参数
            VoiceUpgradeConfigEntity upgradeConfig = voiceUpgradeConfigGateway.getConfigById(recordEntity.getConfigId());// 3、发送命令写入jobId
            if (upgradeConfig.getIzUpgradeSwitch()) {
                String jobId = voiceUpgradeRecordGateway.voiceUpgrade(recordEntity.getImei(), upgradeConfig.getUrl(), upgradeConfig.getIndexList(), recordEntity.getType(), upgradeConfig.getCrc());
                recordEntity.setJobId(jobId);
                voiceUpgradeRecordGateway.updateRecords(recordEntity);
            }
        }
    }

    @Override
    public void voiceUpgradeLogin(List<DeviceCmd> cmdList) {
        List<TenantIdImeiQuery> tenantIdImeiQueries = ConvertorHelper.convert(cmdList, n -> new TenantIdImeiQuery(n.getCommandContext().getTenantId(), n.getImei()));
        List<VoiceUpgradeRecordEntity> noSucRecords = voiceUpgradeRecordGateway.getNoSucRecordsByImeiTenantId(tenantIdImeiQueries);
        if (CollectionUtils.isEmpty(noSucRecords)){
            return;
        }
        List<Long> configIdList = noSucRecords.stream().map(VoiceUpgradeRecordEntity::getConfigId).collect(Collectors.toList());
        List<VoiceUpgradeConfigEntity> upgradeConfigList = voiceUpgradeConfigGateway.getConfigByIdListIgnoreTenantId(configIdList);
        Map<Long, VoiceUpgradeConfigEntity> configMap = upgradeConfigList.stream().collect(Collectors.toMap(VoiceUpgradeConfigEntity::getId, v -> v));
        // 根据configId进行分组for循环
        Map<Long, List<VoiceUpgradeRecordEntity>> recordMap = noSucRecords.stream().collect(Collectors.groupingBy(VoiceUpgradeRecordEntity::getConfigId));

        recordMap.forEach((configId,records)->{
            VoiceUpgradeConfigEntity configEntity = configMap.get(configId);
            if (configEntity.getIzUpgradeSwitch()) {
                this.upgradeVoiceRecordAsyncIgnoreTenantId(records,configEntity);
            }
        });
    }


    @JProfiler
    @Override
    public void voiceSendCmdRes(SendUpgradeCmdResCmd cmd) {
        log.info("voice upgrade return result：{}", cmd);
        VoiceUpgradeRecordEntity records = voiceUpgradeRecordGateway.getRecordByJobId(cmd.getJobId());
        // jobId没有对应记录 或 该记录已被取消（不做操作）
        if (records == null || records.getStatus().equals(DeviceUpgradeStatusEnum.CANCELED.getCode())) {
            return;
        }
        VoiceUpgradeRecordEntity update = new VoiceUpgradeRecordEntity();
        update.setId(records.getId());
        update.updateSendCmdStatus(cmd.getCode());
        update.setJobId(cmd.getJobId());
        voiceUpgradeRecordGateway.updateRecords(update);
    }

    @Override
    public void voiceSendCmdRes(List<SendUpgradeCmdResCmd> cmdList) {
        List<TenantIdJobIdQuery> tenantIdImeiQueries = ConvertorHelper.convert(cmdList, n -> new TenantIdJobIdQuery(n.getCommandContext().getTenantId(), n.getJobId()));
        List<VoiceUpgradeRecordEntity> records = voiceUpgradeRecordGateway.getRecordsByJobIdTenantId(tenantIdImeiQueries);
        if (CollectionUtils.isEmpty(records)){
            return;
        }
        Map<String, SendUpgradeCmdResCmd> jobIdMap = cmdList.stream().collect(Collectors.toMap(SendUpgradeCmdResCmd::getJobId, v -> v));
        List<VoiceUpgradeRecordEntity> collect = records.stream().filter(n -> !n.getStatus().equals(DeviceUpgradeStatusEnum.CANCELED.getCode()))
                .map(n -> {
                    VoiceUpgradeRecordEntity update = new VoiceUpgradeRecordEntity();
                    update.setId(n.getId());
                    update.updateSendCmdStatus(jobIdMap.get(n.getJobId()).getCode());
                    update.setJobId(n.getJobId());
                    return update;
                }).collect(Collectors.toList());
        voiceUpgradeRecordGateway.updateRecordsByIdIgnoreTenantId(collect);
    }

    @JProfiler
    @Override
    public void voiceUpgradeScheduler() {
        // 1、 查询 升级记录表中 未成功未取消的记录
        log.info("voice upgrade scheduler start...");
        List<VoiceUpgradeRecordEntity> noUpgradeRecordList = voiceUpgradeRecordGateway.getNoUpgradeRecordList();
        if (CollectionUtils.isEmpty(noUpgradeRecordList)) {
            return;
        }
        // 2、组装数据
        List<Long> configIds = noUpgradeRecordList.stream().map(VoiceUpgradeRecordEntity::getConfigId).distinct().collect(Collectors.toList());
        List<VoiceUpgradeConfigEntity> configList = voiceUpgradeConfigGateway.getConfigList(configIds);
        Map<Long, List<VoiceUpgradeRecordEntity>> recordListMapByConfigId = noUpgradeRecordList.stream().collect(Collectors.groupingBy(VoiceUpgradeRecordEntity::getConfigId));
        log.info("voice upgrade scheduler,upgrade record List：{}",recordListMapByConfigId);
        for (VoiceUpgradeConfigEntity configEntity : configList) {
            if (!configEntity.getIzUpgradeSwitch()) {
                continue;
            }
            upgradeVoiceRecordAsync(recordListMapByConfigId.get(configEntity.getId()), configEntity);
        }
    }


    @JProfiler
    @OptLog(businessType = OperationTypeEnum.VOICE_UPGRADE_CREAT_TASK)
    @Override
    public Boolean creatTask(VoiceUpgradeCmd cmd) {
        if (!Objects.equals(cmd.getMode(), VoiceUpgradeModeEnum.NOT_UPGRADE_IMEI.getCode())
                && !Objects.equals(cmd.getMode(), VoiceUpgradeModeEnum.ALL_IMEI.getCode())
                && !Objects.equals(cmd.getMode(), VoiceUpgradeModeEnum.IMEI_LIST.getCode())) {
            log.info("VoiceUpgrade---不支持的升级mode：{}", cmd.getMode());
            throw new BizException(ManagementMsgCode.UNSUPPORTED_UPGRADE_MODE);
        }
        if (Objects.equals(cmd.getMode(), VoiceUpgradeModeEnum.IMEI_LIST.getCode()) && StringUtils.isEmpty(cmd.getImeiList())) {
            throw new BizException(ManagementMsgCode.IMEI_NOT_BE_NULL);
        }
        List<String> imeiList = new ArrayList<>();
        VoiceUpgradeConfigEntity configEntity = new VoiceUpgradeConfigEntity();
        // 没有定制过的设备
        if (Objects.equals(cmd.getMode(), VoiceUpgradeModeEnum.NOT_UPGRADE_IMEI.getCode())) {
            // 有服务区
            if (StringUtils.isNotEmpty(cmd.getServiceIdList())) {
                for (Long serviceId : cmd.getServiceIdList()) {
                    configEntity = creatConfig(cmd, serviceId);
                    imeiList = deviceGateway.getImeiBydServiceId(serviceId);
                    imeiList = getNotUpgradeImei(imeiList);
                    creatRecord(imeiList, configEntity.getId());
                }
            } else {
                // 无服务区
                configEntity = creatConfig(cmd, null);
                imeiList = deviceGateway.getImeiList();
                imeiList = getNotUpgradeImei(imeiList);
                creatRecord(imeiList, configEntity.getId());
            }
        } else if (Objects.equals(cmd.getMode(), VoiceUpgradeModeEnum.ALL_IMEI.getCode())) {
            // 全量设备-有服务区
            if (StringUtils.isNotEmpty(cmd.getServiceIdList())) {
                for (Long serviceId : cmd.getServiceIdList()) {
                    configEntity = creatConfig(cmd, serviceId);
                    imeiList = deviceGateway.getImeiBydServiceId(serviceId);
                    creatRecord(imeiList, configEntity.getId());
                }
            } else {
                // 全量设备-无服务区
                configEntity = creatConfig(cmd, null);
                imeiList = deviceGateway.getImeiList();
                creatRecord(imeiList, configEntity.getId());
            }
        } else {
            // 指定imei定制
            configEntity = creatConfig(cmd, null);
            String regex = ",|，";
            imeiList = Arrays.asList(cmd.getImeiList().split(regex));
            creatRecord(imeiList, configEntity.getId());
        }
        return configEntity != null;
    }

    /**
     * 创建设备升级任务
     *
     * @param cmd       入参
     * @param serviceId 服务区id
     * @return
     */
    private VoiceUpgradeConfigEntity creatConfig(VoiceUpgradeCmd cmd, Long serviceId) {
        VoiceUpgradeConfigEntity configEntity = ConvertorHelper.copyProperties(cmd, VoiceUpgradeConfigEntity.class);
        configEntity.setServiceId(serviceId);
        String url = StringUtils.substringAfter(cmd.getUrl(), "://");
        configEntity.setUrl("http://"+url);
        VoiceUpgradeConfigEntity result = voiceUpgradeConfigGateway.creat(configEntity);
        log.info("create voice upgrade task：{}", JsonUtils.toJson(result));
        return result;
    }

    /**
     * 创建设备升级任务记录
     *
     * @param imeiList 设备list
     * @param configId 任务id
     */
    private void creatRecord(List<String> imeiList, Long configId) {
        // 将与当前要升级的 重复的imei的状态改为已取消
        List<String> allInList = null;

        // 获取升级记录里还没有升级的imei 数据库查找
        List<String> recordsImei = voiceUpgradeRecordGateway.getNotUpgradeImei();
        if (StringUtils.isNotEmpty(recordsImei) && StringUtils.isNotEmpty(imeiList)) {
            // 两个imei list取交集
            allInList = new ArrayList<>(imeiList);
            allInList.retainAll(recordsImei);
            // 更改状态
            log.info("voice upgrade,status change to cancel, imeiList：{}",allInList);
            voiceUpgradeRecordGateway.updateStatusToCancelByImeiList(allInList);
        }
        if (StringUtils.isNotEmpty(imeiList)) {
            log.info("voice upgrade,create recode imeiList：{}",imeiList);
            List<VoiceUpgradeRecordEntity> list = new ArrayList<>();
            // 记录当前要升级的设备到记录表
            for (String imei : imeiList) {
                VoiceUpgradeRecordEntity recordEntity = new VoiceUpgradeRecordEntity();
                recordEntity.setImei(imei).setSendCmdStatus(DeviceUpgradeSendCmdStatusEnum.UNSENT.getCode())
                        .setStatus(DeviceUpgradeStatusEnum.NOT_RETURN.getCode()).setConfigId(configId);
                list.add(recordEntity);
            }
            voiceUpgradeRecordGateway.create(list);
        }

    }

    /**
     * 取两个集合 交集之外的 集
     *
     * @param imeiList
     * @return
     */
    private List<String> getNotUpgradeImei(List<String> imeiList) {
        // 获取在记录表里的所有设备
        List<String> imeiRecordList = voiceUpgradeRecordGateway.getImeiList();
        // 取两个设备的交集之外的集合
        List<String> tempImeiList = new ArrayList<>(imeiList);
        imeiList.removeAll(imeiRecordList);
        imeiRecordList.removeAll(tempImeiList);
        imeiList.addAll(imeiRecordList);
        return imeiList;
    }

    @JProfiler
    @Override
    public void voiceTypeRes(VoiceUpgradeTypeResCmd cmd) {
        log.info("voice upgrade report result：{}",cmd);
        VoiceUpgradeRecordEntity recordEntity = voiceUpgradeRecordGateway.getNoSucRecordsByImei(cmd.getImei());
        if (recordEntity == null) {
            return;
        }
        VoiceUpgradeRecordEntity update = new VoiceUpgradeRecordEntity();
        update.setId(recordEntity.getId());
        update.setType(cmd.getType());
        if (!cmd.getUpgradeSuc()) {
            // 升级失败
            update.setStatus(DeviceUpgradeStatusEnum.FAIL.getCode());
            voiceUpgradeRecordGateway.updateRecords(update);
            log.info("voice upgrade report result,升级失败：{}",cmd.getImei());
            return;
        }
        if (cmd.getType() == null){
            update.setStatus(DeviceUpgradeStatusEnum.SUCCESS.getCode());
            voiceUpgradeRecordGateway.updateRecords(update);
            log.info("voice upgrade report result,升级成功：{}",cmd.getImei());
            return;
        }
        VoiceUpgradeConfigEntity upgradeConfig = voiceUpgradeConfigGateway.getConfigById(recordEntity.getConfigId());
        if (cmd.getUpgradeSuc() || upgradeConfig.getType().equals(cmd.getType())) {
            update.setStatus(DeviceUpgradeStatusEnum.SUCCESS.getCode());
            voiceUpgradeRecordGateway.updateRecords(update);
            log.info("voice upgrade report result,升级成功：{}",cmd.getImei());
            return;
        }
        voiceUpgradeRecordGateway.updateRecords(update);
    }

    @JProfiler
    @OptLog(businessType = OperationTypeEnum.VOICE_UPGRADE_PAGE)
    @Override
    public PageDTO<VoiceUpgradeCo> configPageList(VoiceUpgradePageQuery pageQuery) {
        PageDTO<VoiceUpgradeConfigEntity> entityPageDTO = voiceUpgradeConfigGateway.pageList(pageQuery.getPageNum(), pageQuery.getPageSize());
        return ConvertorHelper.convert(entityPageDTO, VoiceUpgradeCo.class);
    }

    @JProfiler
    @OptLog(businessType = OperationTypeEnum.VOICE_UPGRADE_RECORD_PAGE)
    @Override
    public PageDTO<VoiceUpgradeRecordCo> recordPageList(VoiceUpgradeRecodePageQuery pageQuery) {
        PageDTO<VoiceUpgradeRecordEntity> entityPageDTO = voiceUpgradeRecordGateway.pageList(pageQuery.getPageNum(), pageQuery.getPageSize(), pageQuery.getConfigId());
        return ConvertorHelper.convert(entityPageDTO, VoiceUpgradeRecordCo.class);
    }

    @JProfiler
    @OptLog(businessType = OperationTypeEnum.VOICE_UPGRADE_UPGRADE_STOP)
    @Override
    public Boolean stopOrRestore(VoiceUpgradeButtonCmd cmd) {
        return voiceUpgradeConfigGateway.stopOrRecoverUpgrade(cmd.getId());
    }

    @JProfiler
    @OptLog(businessType = OperationTypeEnum.VOICE_UPGRADE_UPGRADE_NOW)
    @Override
    public Boolean upgradeNow(VoiceUpgradeButtonCmd cmd) {
        VoiceUpgradeConfigEntity configEntity = voiceUpgradeConfigGateway.getConfigById(cmd.getId());
        if (Objects.isNull(configEntity) || !configEntity.getIzUpgradeSwitch()) {
            log.info("无效id或升级开关关闭: {}", cmd.getId());
            throw new BizException(ManagementMsgCode.INVALID_ID_OR_SWITCH_CLOSE);
        }
        // 当前任务下未发送命令的
        List<VoiceUpgradeRecordEntity> recordEntityList = voiceUpgradeRecordGateway.getNoUpgradeRecordListByConfigId(configEntity.getId());
        log.info("device upgrade,upgradeNow imeiList: {}", JsonUtils.toJson(recordEntityList));
        // 下发命令
        if (recordEntityList.size() > 0) {
            upgradeVoiceRecordAsync(recordEntityList, configEntity);
        }
        return true;
    }


    private void upgradeVoiceRecordAsync(List<VoiceUpgradeRecordEntity> recordEntityList, VoiceUpgradeConfigEntity configEntity) {
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        List<List<VoiceUpgradeRecordEntity>> partition = Lists.partition(recordEntityList, 5);
        for (List<VoiceUpgradeRecordEntity> voiceUpgradeRecordEntities : partition) {
            try {
                upgradeExecutor.execute(new Runnable() {
                    @JProfiler
                    @Override
                    public void run() {
                        try {
                            CommandContextHolder.setCommandContext(commandContext);
                            for (VoiceUpgradeRecordEntity recordEntity : voiceUpgradeRecordEntities) {
                                String jobId = voiceUpgradeRecordGateway.voiceUpgrade(recordEntity.getImei(), configEntity.getUrl(), configEntity.getIndexList(), configEntity.getType(), configEntity.getCrc());
                                recordEntity.setJobId(jobId);
                                voiceUpgradeRecordGateway.setJobIdBind(jobId,recordEntity.getId());
                            }
//                            voiceUpgradeRecordGateway.updateBatch(voiceUpgradeRecordEntities);
                        } finally {
                            CommandContextHolder.clearContext();
                        }
                    }
                });
            } catch (Exception e) {
                log.info("voice upgrade thread fail");
            }
        }
    }


    private void upgradeVoiceRecordAsyncIgnoreTenantId(List<VoiceUpgradeRecordEntity> recordEntityList, VoiceUpgradeConfigEntity configEntity) {
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        List<List<VoiceUpgradeRecordEntity>> partition = Lists.partition(recordEntityList, 5);
        for (List<VoiceUpgradeRecordEntity> voiceUpgradeRecordEntities : partition) {
            try {
                upgradeExecutor.execute(new Runnable() {
                    @JProfiler
                    @Override
                    public void run() {
                        try {
                            CommandContextHolder.setCommandContext(commandContext);
                            for (VoiceUpgradeRecordEntity recordEntity : voiceUpgradeRecordEntities) {
                                String jobId = voiceUpgradeRecordGateway.voiceUpgrade(recordEntity.getImei(), configEntity.getUrl(), configEntity.getIndexList(), configEntity.getType(), configEntity.getCrc(),recordEntity.getTenantId());
                                recordEntity.setJobId(jobId);
                                voiceUpgradeRecordGateway.setJobIdBind(jobId,recordEntity.getId(),recordEntity.getTenantId());
                            }
                        } finally {
                            CommandContextHolder.clearContext();
                        }
                    }
                });
            } catch (Exception e) {
                log.info("voice upgrade thread fail");
            }
        }
    }

}
