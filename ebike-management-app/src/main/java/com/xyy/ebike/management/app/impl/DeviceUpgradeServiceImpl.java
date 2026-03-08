package com.xyy.ebike.management.app.impl;

import com.google.common.collect.Lists;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.DeviceImeiVersionCo;
import com.xyy.ebike.management.api.clientobject.DeviceUpgradeListCo;
import com.xyy.ebike.management.api.clientobject.DeviceUpgradeRecordCo;
import com.xyy.ebike.management.api.clientobject.DeviceVersionImeiCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.DeviceImeiVersionQuery;
import com.xyy.ebike.management.api.query.DeviceUpgradePageQuery;
import com.xyy.ebike.management.api.query.DeviceUpgradeRecordPageQuery;
import com.xyy.ebike.management.app.DeviceUpgradeService;
import com.xyy.ebike.management.app.utils.ExcelUtils;
import com.xyy.ebike.management.app.utils.LocalIExcelI18nHandler;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.DeviceUpgradeModeEnum;
import com.xyy.ebike.management.common.enums.DeviceUpgradeSendCmdStatusEnum;
import com.xyy.ebike.management.common.enums.DeviceUpgradeStatusEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.DeviceEntity;
import com.xyy.ebike.management.domain.entity.DeviceUpgradeConfigEntity;
import com.xyy.ebike.management.domain.entity.DeviceUpgradeRecordEntity;
import com.xyy.ebike.management.domain.gateway.DeviceGateway;
import com.xyy.ebike.management.domain.gateway.DeviceUpgradeConfigGateway;
import com.xyy.ebike.management.domain.gateway.DeviceUpgradeRecordGateway;
import com.xyy.ebike.management.domain.query.TenantIdImeiQuery;
import com.xyy.ebike.management.domain.query.TenantIdJobIdQuery;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

/**
 * <p>
 * 设备固件升级配置 服务实现类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-07
 */
@Service
@Slf4j
public class DeviceUpgradeServiceImpl implements DeviceUpgradeService {

    @Autowired
    private DeviceUpgradeConfigGateway deviceUpgradeConfigGateway;

    @Autowired
    private DeviceUpgradeRecordGateway deviceUpgradeRecordGateway;

    @Autowired
    private DeviceGateway deviceGateway;

    @Resource(name = "upgradeExecutor")
    private Executor upgradeExecutor;

    private static final Integer UPGRADE_COUNT = 5;

    @JProfiler
    @Override
    public void deviceUpgradeLogin(DeviceUpgradeLoginCmd cmd) {
        log.info("device upgrade,device login: {}", cmd);
        DeviceUpgradeRecordEntity noSucRecords = deviceUpgradeRecordGateway.getNoSucRecordsByImei(cmd.getImei());
        if (noSucRecords == null) {
            return;
        }
        DeviceUpgradeConfigEntity upgradeConfig = deviceUpgradeConfigGateway.getConfigById(noSucRecords.getConfigId());
        // 1、 是否完成判断
        if (compareVersion(number2Version(cmd.getVersion()), number2Version(upgradeConfig.getTargetVersion()),true)) {
            // 更新成功 修改记录完成状态
            noSucRecords.setStatus(DeviceUpgradeStatusEnum.SUCCESS.getCode());
            noSucRecords.setDeviceVersion(cmd.getVersion());
            deviceUpgradeRecordGateway.updateRecords(noSucRecords);
            log.info("device upgrade,device login,升级成功：{}", cmd.getImei());
            return;
        }
        // 判断是否发送 已发送且未完成 状态改为 更新失败
        if (noSucRecords.getSendCmdStatus().equals(DeviceUpgradeSendCmdStatusEnum.SENT_SUCCESS.getCode())) {
            noSucRecords.setDeviceVersion(cmd.getVersion());
            noSucRecords.setStatus(DeviceUpgradeStatusEnum.FAIL.getCode());
            log.info("device upgrade,device login,升级失败：{}", cmd.getImei());
        }
        // 未完成 发送请求
        if (upgradeConfig.getIzUpgradeSwitch()
                &&compareVersion(number2Version(upgradeConfig.getOriginalVersion()), number2Version(cmd.getVersion()),true)
                && noSucRecords.addAndGetUpgradeCount() < UPGRADE_COUNT) {
            String jobId = deviceUpgradeRecordGateway.deviceUpgrade(noSucRecords.getImei(), upgradeConfig.getUrl(), upgradeConfig.getCrc(), upgradeConfig.getTargetVersion());
            if (StringUtils.isEmpty(jobId)) {
                return;
            }
            noSucRecords.setJobId(jobId);
            log.info("device upgrade,device login,重新升级：{}", cmd.getImei());
        }
        deviceUpgradeRecordGateway.updateRecords(noSucRecords);
    }

    @Override
    public void deviceUpgradeLogin(List<DeviceCmd> cmdList) {
        List<TenantIdImeiQuery> tenantIdImeiQueries = ConvertorHelper.convert(cmdList, n -> new TenantIdImeiQuery(n.getCommandContext().getTenantId(), n.getImei()));
        List<DeviceUpgradeRecordEntity> noSucRecords = deviceUpgradeRecordGateway.getNoSucRecordsByImeiTenantId(tenantIdImeiQueries);
        if (CollectionUtils.isEmpty(noSucRecords)){
            return;
        }
        List<Long> configIdList = noSucRecords.stream().map(DeviceUpgradeRecordEntity::getConfigId).collect(Collectors.toList());
        List<DeviceUpgradeConfigEntity> upgradeConfigList = deviceUpgradeConfigGateway.getConfigByIdListIgnoreTenantId(configIdList);
        Map<Long, DeviceUpgradeConfigEntity> configMap = upgradeConfigList.stream().collect(Collectors.toMap(DeviceUpgradeConfigEntity::getId, v -> v));
        // 根据configId进行分组for循环
        Map<Long, List<DeviceUpgradeRecordEntity>> recordMap = noSucRecords.stream().collect(Collectors.groupingBy(DeviceUpgradeRecordEntity::getConfigId));
        Map<String, DeviceCmd> collect = cmdList.stream().collect(Collectors.toMap(n -> n.getCommandContext().getTenantId() + "_" + n.getImei(), v1 -> v1));

        List<DeviceUpgradeRecordEntity> updateRecords = new ArrayList<>();
        recordMap.forEach((configId,records)->{
            DeviceUpgradeConfigEntity configEntity = configMap.get(configId);
            List<DeviceUpgradeRecordEntity> upgradeRecords = new ArrayList<>();
            for (DeviceUpgradeRecordEntity record : records) {
                // 获取对应的的 DeviceCmd 入参
                DeviceCmd deviceCmd = collect.get(record.getTenantId() + "_" + record.getImei());
                // 1、 是否完成判断
                if (compareVersion(number2Version(deviceCmd.getVersion()), number2Version(configEntity.getTargetVersion()),true)) {
                    // 更新成功 修改记录完成状态
                    record.setStatus(DeviceUpgradeStatusEnum.SUCCESS.getCode());
                    record.setDeviceVersion(deviceCmd.getVersion());
                    log.info("device upgrade,device login,升级成功：{}", deviceCmd.getImei());
                }
                // 判断是否发送 已发送且未完成 状态改为 更新失败
                else if (record.getSendCmdStatus().equals(DeviceUpgradeSendCmdStatusEnum.SENT_SUCCESS.getCode())) {
                    record.setDeviceVersion(deviceCmd.getVersion());
                    record.setStatus(DeviceUpgradeStatusEnum.FAIL.getCode());
                    log.info("device upgrade,device login,升级失败：{}", deviceCmd.getImei());
                }
                // 获取需要重新升级的 记录
                if (configEntity.getIzUpgradeSwitch()
                        &&compareVersion(number2Version(configEntity.getOriginalVersion()), number2Version(deviceCmd.getVersion()),true)
                        && record.addAndGetUpgradeCount() < UPGRADE_COUNT) {
                    upgradeRecords.add(record);
                }
                updateRecords.add(record);
            }
            if (!CollectionUtils.isEmpty(upgradeRecords)){
                deviceVoiceRecordAsyncIgnoreTenantId(upgradeRecords,configEntity);
            }
        });
        // 更新记录
        if (!CollectionUtils.isEmpty(updateRecords)) {
            deviceUpgradeRecordGateway.updateRecordsByIdIgnoreTenantId(updateRecords);
        }
    }

    @JProfiler
    @Override
    public void upgradeScheduler() {
        // 1、 查询 升级记录表中 未成功未取消的记录
        log.info("device upgrade scheduler start");
        List<DeviceUpgradeRecordEntity> noUpgradeRecordList = deviceUpgradeRecordGateway.getNoUpgradeRecordList();
        if (CollectionUtils.isEmpty(noUpgradeRecordList)) {
            return;
        }
        // 2、组装数据
        List<Long> configIds = noUpgradeRecordList.stream().map(DeviceUpgradeRecordEntity::getConfigId).distinct().collect(Collectors.toList());
        List<DeviceUpgradeConfigEntity> configList = deviceUpgradeConfigGateway.getConfigList(configIds);
        Map<Long, List<DeviceUpgradeRecordEntity>> recordListMapByConfigId = noUpgradeRecordList.stream().collect(Collectors.groupingBy(DeviceUpgradeRecordEntity::getConfigId));
        log.info("device upgrade scheduler recordList:{}", recordListMapByConfigId);
        List<Long> noNeedUpgradeIdList = new ArrayList<Long>();
        for (DeviceUpgradeConfigEntity configEntity : configList) {
            if (!configEntity.getIzUpgradeSwitch()) {
                continue;
            }
            List<DeviceUpgradeRecordEntity> recordEntities = recordListMapByConfigId.get(configEntity.getId());
            // 如果设备现版本和升级配置中的原版本不一致则无需升级
            for (DeviceUpgradeRecordEntity recordEntity : recordEntities) {
               if (!compareVersion(number2Version(configEntity.getOriginalVersion()), number2Version(recordEntity.getDeviceVersion()),true)){
                   recordEntities.remove(recordEntity);
                   noNeedUpgradeIdList.add(recordEntity.getId());
               }
            }
            deviceVoiceRecordAsync(recordEntities, configEntity);
        }
        deviceUpgradeRecordGateway.updateStatusBatch(noNeedUpgradeIdList,DeviceUpgradeStatusEnum.CANCELED.getCode());
    }

    @JProfiler
    @OptLog(businessType = OperationTypeEnum.DEVICE_UPGRADE_CREAT_TASK)
    @Override
    public Boolean creatTask(DeviceUpgradeCmd cmd) {
        if (!Objects.equals(cmd.getMode(), DeviceUpgradeModeEnum.URL_UPGRADE.getCode())
                && !Objects.equals(cmd.getMode(), DeviceUpgradeModeEnum.IMEI_UPGRADE.getCode())) {
            log.info("DeviceUpgrade---不支持的升级mode：{}", cmd.getMode());
            throw new BizException(ManagementMsgCode.UNSUPPORTED_UPGRADE_MODE);
        }
        if (Objects.equals(cmd.getMode(), DeviceUpgradeModeEnum.IMEI_UPGRADE.getCode()) && StringUtils.isEmpty(cmd.getImei())) {
            throw new BizException(ManagementMsgCode.IMEI_NOT_BE_NULL);
        }
        // 比较版本
        Boolean izVersionSuc = compareVersion(cmd.getOriginalVersion(), cmd.getTargetVersion(),false);
        if (!izVersionSuc) {
            throw new BizException(ManagementMsgCode.TARGET_VERSION_ERROR);
        }
        // 1、将版本号转为数字
        Long originalVersion = version2Number(cmd.getOriginalVersion());
        Long targetVersion = version2Number(cmd.getTargetVersion());
        // 2、路径升级 有serviceId限制
        List<String> imeiList = new ArrayList<>();
        DeviceUpgradeConfigEntity configEntity = new DeviceUpgradeConfigEntity();
        if (Objects.equals(cmd.getMode(), DeviceUpgradeModeEnum.URL_UPGRADE.getCode())) {
            if (StringUtils.isNotEmpty(cmd.getServiceIds())) {
                for (Long serviceId : cmd.getServiceIds()) {
                    configEntity = creatConfig(cmd, serviceId, originalVersion, targetVersion);
                    imeiList = deviceGateway.getImeiBydVersionAndServiceId(originalVersion, serviceId);
                    creatRecord(imeiList, configEntity.getId());
                }
            } else {
                configEntity = creatConfig(cmd, null, originalVersion, targetVersion);
                imeiList = deviceGateway.getImeiBydVersion(originalVersion);
                creatRecord(imeiList, configEntity.getId());
            }
        } else {
            // 3、指定imei升级
            configEntity = creatConfig(cmd, null, originalVersion, targetVersion);
            String regex = ",|，";
            imeiList = Arrays.asList(cmd.getImei().split(regex));
            creatRecord(imeiList, configEntity.getId());
        }
        return configEntity != null;
    }

    @JProfiler
    @Override
    public List<DeviceImeiVersionCo> countImeiVersion(DeviceImeiVersionQuery query) {
        return ConvertorHelper.convert(deviceGateway.countImeiVersion(), DeviceImeiVersionCo.class);
    }

    @JProfiler
    @Override
    public void exportImei(String deviceVersion, HttpServletResponse response) {
        Long version = version2Number(deviceVersion);
        List<DeviceEntity> entityList = deviceGateway.getImeiListByVersion(version);
        try {
            // todo 获取国际化文件名
            LocalIExcelI18nHandler handler = new LocalIExcelI18nHandler();
            String fileName = "imeiList";
            ExcelUtils.exportExcel(ConvertorHelper.convert(entityList, DeviceVersionImeiCo.class), null, "", DeviceVersionImeiCo.class, fileName, response);
        } catch (Exception e) {
            log.error("设备升级-设备信息导出失败：{}", e);
            throw new BizException(ManagementMsgCode.FILE_PARSE_ERROR);
        }

    }

    @JProfiler
    @OptLog(businessType = OperationTypeEnum.DEVICE_UPGRADE_PAGE)
    @Override
    public PageDTO<DeviceUpgradeListCo> getPageList(DeviceUpgradePageQuery pageQuery) {
        PageDTO<DeviceUpgradeConfigEntity> listCoPageDTO = deviceUpgradeConfigGateway.getPageList(pageQuery.getPageNum(), pageQuery.getPageSize());
        return ConvertorHelper.convert(listCoPageDTO, n -> {
            DeviceUpgradeListCo listCo = ConvertorHelper.copyProperties(n, DeviceUpgradeListCo.class);
            listCo.setOriginalVersion(number2Version(n.getOriginalVersion()));
            listCo.setTargetVersion(number2Version(n.getTargetVersion()));
            return listCo;
        });
    }

    @JProfiler
    @OptLog(businessType = OperationTypeEnum.DEVICE_UPGRADE_RECORD_PAGE)
    @Override
    public PageDTO<DeviceUpgradeRecordCo> getRecordPageList(DeviceUpgradeRecordPageQuery pageQuery) {
        PageDTO<DeviceUpgradeRecordEntity> recordEntityPageDTO = deviceUpgradeRecordGateway.getRecordPageList(pageQuery.getPageNum()
                , pageQuery.getPageSize(), pageQuery.getConfigId());
        return ConvertorHelper.convert(recordEntityPageDTO, DeviceUpgradeRecordCo.class);
    }

    @JProfiler
    @Override
    public void deviceSendCmdRes(SendUpgradeCmdResCmd cmd) {
        log.info("device upgrade report result: {}",cmd);
        DeviceUpgradeRecordEntity records = deviceUpgradeRecordGateway.getRecordByJobId(cmd.getJobId());
        // jobId没有对应记录 或 该记录已被取消（不做操作）
        if (records == null || records.getStatus().equals(DeviceUpgradeStatusEnum.CANCELED.getCode())) {
            return;
        }
        records.updateSendCmdStatus(cmd.getCode());
        records.setJobId(cmd.getJobId());
        deviceUpgradeRecordGateway.updateRecords(records);
    }

    @Override
    public void deviceSendCmdRes(List<SendUpgradeCmdResCmd> cmdList) {
        List<TenantIdJobIdQuery> tenantIdImeiQueries = ConvertorHelper.convert(cmdList, n -> new TenantIdJobIdQuery(n.getCommandContext().getTenantId(), n.getJobId()));
        List<DeviceUpgradeRecordEntity> records = deviceUpgradeRecordGateway.getRecordsByJobIdTenantId(tenantIdImeiQueries);
        if (CollectionUtils.isEmpty(records)){
            return;
        }
        Map<String, SendUpgradeCmdResCmd> jobIdMap = cmdList.stream().collect(Collectors.toMap(SendUpgradeCmdResCmd::getJobId, v -> v,(v1,v2)->v1));
        List<DeviceUpgradeRecordEntity> collect = records.stream().filter(n -> !n.getStatus().equals(DeviceUpgradeStatusEnum.CANCELED.getCode()))
                .map(n -> {
                    DeviceUpgradeRecordEntity update = new DeviceUpgradeRecordEntity();
                    update.setId(n.getId());
                    update.updateSendCmdStatus(jobIdMap.get(n.getJobId()).getCode());
                    update.setJobId(n.getJobId());
                    return update;
                }).collect(Collectors.toList());
        deviceUpgradeRecordGateway.updateRecordsByIdIgnoreTenantId(collect);
    }

    @JProfiler
    @OptLog(businessType = OperationTypeEnum.DEVICE_UPGRADE_UPGRADE_STOP)
    @Override
    public Boolean stopOrRecoverUpgrade(DeviceUpgradeButtonCmd cmd) {
        return deviceUpgradeConfigGateway.stopOrRecoverUpgrade(cmd.getId());
    }

    @JProfiler
    @OptLog(businessType = OperationTypeEnum.DEVICE_UPGRADE_UPGRADE_NOW)
    @Override
    public Boolean upgradeNow(DeviceUpgradeButtonCmd cmd) {
        DeviceUpgradeConfigEntity configEntity = deviceUpgradeConfigGateway.getConfigById(cmd.getId());
        if (Objects.isNull(configEntity) || !configEntity.getIzUpgradeSwitch()) {
            log.info("无效id或升级开关关闭: {}", cmd.getId());
            throw new BizException(ManagementMsgCode.INVALID_ID_OR_SWITCH_CLOSE);
        }
        // 当前任务下未发送命令的
        List<DeviceUpgradeRecordEntity> recordEntityList = deviceUpgradeRecordGateway.getNoUpgradeRecordListByConfigId(configEntity.getId());
        log.info("device upgrade,upgradeNow imeiList: {}", recordEntityList);
        // 下发命令
        if (recordEntityList.size() > 0) {
            deviceVoiceRecordAsync(recordEntityList, configEntity);
        }
        return true;
    }


    /**
     * 版本号转数字。8.1.2转 0x80102
     *
     * @param strVersion
     * @return
     */
    private static Long version2Number(String strVersion) {
        String[] strArr = strVersion.split("\\.");
        Long[] longArr = new Long[4];
        for (int i = 0; i < strArr.length; i++) {
            longArr[i] = Long.valueOf(strArr[i]);
        }
        if (strArr.length > 3){
            return (longArr[0] << 24) + (longArr[1] << 16) + (longArr[2]<<8) + (longArr[3]);
        }
        return (longArr[0] << 16) + (longArr[1]<<8) + (longArr[2]);
    }

    /**
     * 创建设备升级任务
     *
     * @param cmd             入参
     * @param serviceId       服务区id
     * @param originalVersion 原版本
     * @param targetVersion   目标版本
     * @return
     */
    private DeviceUpgradeConfigEntity creatConfig(DeviceUpgradeCmd cmd, Long serviceId, Long originalVersion, Long targetVersion) {
        DeviceUpgradeConfigEntity configEntity = ConvertorHelper.copyProperties(cmd, DeviceUpgradeConfigEntity.class);
        configEntity.setOriginalVersion(originalVersion).setTargetVersion(targetVersion).setServiceId(serviceId);
        DeviceUpgradeConfigEntity result = deviceUpgradeConfigGateway.creat(configEntity);
        log.info("create device upgrade task：{}", result);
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
        List<String> recordsImei = deviceUpgradeRecordGateway.getNotUpgradeImei();
        if (StringUtils.isNotEmpty(recordsImei) && StringUtils.isNotEmpty(imeiList)) {
            // 两个imei list取交集
            allInList = new ArrayList<>(imeiList);
            allInList.retainAll(recordsImei);
            // 更改状态
            log.info("device upgrade,status change to cancel, imeiList：{}",allInList);
            deviceUpgradeRecordGateway.updateStatusToCancelByImeiList(allInList);
        }
        if (StringUtils.isNotEmpty(imeiList)) {
            log.info("device upgrade,create recode imeiList：{}",imeiList);
            List<DeviceUpgradeRecordEntity> list = new ArrayList<>();
            // 记录当前要升级的设备到记录表
            for (String imei : imeiList) {
                DeviceUpgradeRecordEntity recordEntity = new DeviceUpgradeRecordEntity();
                recordEntity.setImei(imei).setSendCmdStatus(DeviceUpgradeSendCmdStatusEnum.UNSENT.getCode())
                        .setStatus(DeviceUpgradeStatusEnum.NOT_RETURN.getCode()).setConfigId(configId).setUpgradeCount(0);
                list.add(recordEntity);
            }
            deviceUpgradeRecordGateway.create(list);
        }
    }

    private static String number2Version(Long number) {
        if (number > 16777215){
            return ((number & 0xff000000) >> 24) + "." + ((number & 0xff0000) >> 16) + "." + ((number & 0xff00)>>8)+"."+(number & 0xff);
        }
        return ((number & 0xff0000) >> 16) + "." + ((number & 0xff00)>>8)+"."+(number & 0xff);
    }


    /**
     *  xxx.xxx.xxx
     * @param originalVersion
     * @param targetVersion
     * @param izComplete 是否判断第三位
     * @return
     */
    private Boolean compareVersion(String originalVersion, String targetVersion , Boolean izComplete){
        String[] originalVersionArr = originalVersion.split("\\.");
        String[] targetVersionArr = targetVersion.split("\\.");
        if (originalVersionArr.length != targetVersionArr.length){
            throw new BizException(ManagementMsgCode.PARAM_ERROR);
        }
        Boolean compareNumberOne =  Objects.equals(Integer.parseInt(originalVersionArr[0]),Integer.parseInt(targetVersionArr[0]));
        if (originalVersionArr.length == 3){
//            Boolean compareNumberTwo =  Objects.equals(Integer.parseInt(originalVersionArr[1]),Integer.parseInt(targetVersionArr[1]));
//            Boolean targetNumberTwo = Objects.equals(Integer.parseInt(targetVersionArr[1]),255);
            Boolean izVersionSuc = compareNumberOne; //(&& (compareNumberTwo || targetNumberTwo));
            if (izComplete){
                Boolean compareNumberThree = Objects.equals(Integer.parseInt(originalVersionArr[2]),Integer.parseInt(targetVersionArr[2]));
                izVersionSuc = izVersionSuc && compareNumberThree;
            }
            return izVersionSuc;
        }else {
            Boolean compareNumberTwo =  Objects.equals(Integer.parseInt(originalVersionArr[1]),Integer.parseInt(targetVersionArr[1]));
//            Boolean compareNumberThree =  Objects.equals(Integer.parseInt(originalVersionArr[2]),Integer.parseInt(targetVersionArr[2]));
//            Boolean targetNumberThree = Objects.equals(Integer.parseInt(targetVersionArr[2]),255);
            Boolean izVersionSuc = (compareNumberOne && compareNumberTwo); //&& (compareNumberThree || targetNumberThree));
            if (izComplete){
                Boolean compareNumberFour = Objects.equals(Integer.parseInt(originalVersionArr[3]),Integer.parseInt(targetVersionArr[3]));
                izVersionSuc = izVersionSuc && compareNumberFour;
            }
            return izVersionSuc;
        }

    }

    private void deviceVoiceRecordAsync(List<DeviceUpgradeRecordEntity> recordEntityList, DeviceUpgradeConfigEntity configEntity) {
        log.info("voice upgrade thread start");
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        List<List<DeviceUpgradeRecordEntity>> partition = Lists.partition(recordEntityList, 5);
        for (List<DeviceUpgradeRecordEntity> recordEntities : partition) {
            try {
                upgradeExecutor.execute(new Runnable() {
                    @JProfiler
                    @Override
                    public void run() {
                        try {
                            CommandContextHolder.setCommandContext(commandContext);
                            for (DeviceUpgradeRecordEntity recordEntity : recordEntities) {
                                String jobId = deviceUpgradeRecordGateway.deviceUpgrade(recordEntity.getImei(), configEntity.getUrl(), configEntity.getCrc(), configEntity.getTargetVersion());
                                recordEntity.setJobId(jobId);
                                deviceUpgradeRecordGateway.setJobIdBind(jobId,recordEntity.getId());
                            }
//                            deviceUpgradeRecordGateway.updateBatch(recordEntities);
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

    private void deviceVoiceRecordAsyncIgnoreTenantId(List<DeviceUpgradeRecordEntity> recordEntityList, DeviceUpgradeConfigEntity configEntity) {
        log.info("voice upgrade thread start");
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        List<List<DeviceUpgradeRecordEntity>> partition = Lists.partition(recordEntityList, 5);
        for (List<DeviceUpgradeRecordEntity> recordEntities : partition) {
            try {
                upgradeExecutor.execute(new Runnable() {
                    @JProfiler
                    @Override
                    public void run() {
                        try {
                            CommandContextHolder.setCommandContext(commandContext);
                            for (DeviceUpgradeRecordEntity recordEntity : recordEntities) {
                                String jobId = deviceUpgradeRecordGateway.deviceUpgrade(recordEntity.getImei(), configEntity.getUrl(), configEntity.getCrc(), configEntity.getTargetVersion(),recordEntity.getTenantId());
                                recordEntity.setJobId(jobId);
                                deviceUpgradeRecordGateway.setJobIdBind(jobId,recordEntity.getId(),recordEntity.getTenantId());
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
