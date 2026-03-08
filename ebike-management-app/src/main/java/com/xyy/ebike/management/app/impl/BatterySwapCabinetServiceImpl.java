package com.xyy.ebike.management.app.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.*;
import com.xyy.ebike.management.api.dataobject.*;
import com.xyy.ebike.management.api.dto.TenantCodeCmd;
import com.xyy.ebike.management.api.excel.BatterySwapCabinetExportVo;
import com.xyy.ebike.management.api.query.*;
import com.xyy.ebike.management.api.vo.*;
import com.xyy.ebike.management.app.*;
import com.xyy.ebike.management.app.es.dto.BatterySwapCabinetRemoteResultES;
import com.xyy.ebike.management.app.es.dto.DeviceAlarmDataES;
import com.xyy.ebike.management.app.es.dto.DeviceBatterySwapCabinetDoorES;
import com.xyy.ebike.management.app.es.dto.DeviceBatterySwapCabinetES;
import com.xyy.ebike.management.app.es.mapper.BatterySwapCabinetRemoteResultESMapper;
import com.xyy.ebike.management.app.es.service.EsAsyncService;
import com.xyy.ebike.management.app.mapper.BatterySwapCabinetRemoteResultMapper;
import com.xyy.ebike.management.app.mapper.DeviceBatterySwapCabinetDoorMapper;
import com.xyy.ebike.management.app.mapper.DeviceBatterySwapCabinetMapper;
import com.xyy.ebike.management.app.netty.ChannelManager;
import com.xyy.ebike.management.app.netty.ServerIpAddress;
import com.xyy.ebike.management.app.utils.ExcelUtils;
import com.xyy.ebike.management.common.config.IpMappingConfig;
import com.xyy.ebike.management.common.constant.DeviceRedisKey;
import com.xyy.ebike.management.common.constant.DeviceTcpMsgContent;

import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.gateway.EntityGateway;
import com.xyy.exception.BizException;
import com.xyy.redis.RedisMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.C;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * @author JIA BOYAN
 * date 2025/07/16
 * @Description TODO
 */
@RestController
@Slf4j
public class BatterySwapCabinetServiceImpl implements BatterySwapCabinetService {

    @Autowired
    private EntityGateway entityGateway;

    @Autowired
    private IDeviceBaseInfoService deviceBaseInfoService;

    @Autowired
    private IDeviceAlarmDataService deviceAlarmDataService;

    @Autowired
    private IDeviceBatterySwapCabinetService deviceBatterySwapCabinetService;

    @Autowired
    private IDeviceBatterySwapCabinetDoorService deviceBatterySwapCabinetDoorService;

    @Autowired
    @Qualifier("mainChannelManager")
    private ChannelManager mainChannelManager;

    @Autowired
    @Qualifier("backupChannelManager")
    private ChannelManager backupChannelManager;

    @Autowired
    private IBatterySwapCabinetRemoteResultService batterySwapCabinetRemoteResultService;
    @Autowired
    private BatterySwapCabinetRemoteResultESMapper batterySwapCabinetRemoteResultEsMapper;
    @Autowired
    private EsAsyncService esAsyncService;
    @Autowired
    private RedisMapper redisMapper;
    @Autowired
    private ServerIpAddress serverIpAddress;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private IpMappingConfig ipMappingConfig;

    @Autowired
    private IMainboardCabinetBindService mainboardCabinetBindService;
    @Autowired
    private DeviceBatterySwapCabinetMapper deviceBatterySwapStationMapper;
    @Autowired
    private DeviceBatterySwapCabinetDoorMapper deviceBatterySwapCabinetDoorMapper;
    @Autowired
    private BatterySwapCabinetRemoteResultMapper batterySwapCabinetRemoteResultMapper;


    @Transactional(rollbackFor = Exception.class)  // 新增事务注解
    @Override
    public CabResult login(Map<String, Object> messageMap) {
        String devId = null;
        Integer msgType = null;
        String txnNo = null;
        String imsi = null;
        String switchCabStatus = null;
        String hardVersion = null;
        String softVersion = null;
        String protocolVersion = null;
        Integer devType = null;
        try {
            devId = String.valueOf(messageMap.get("devId"));
            devType=Integer.valueOf(String.valueOf(messageMap.get("devType")));
            msgType = DeviceTcpMsgContent.LOGIN_RETURN;

            txnNo = Optional.of(String.valueOf(messageMap.get("txnNo"))).map(String.class::cast).orElse(String.valueOf(System.currentTimeMillis()));

            imsi = Optional.ofNullable(messageMap.get("imsi")).map(String.class::cast).orElse(null);
            hardVersion = Optional.ofNullable(messageMap.get("hardVersion")).map(String.class::cast).orElse(null);
            softVersion = Optional.ofNullable(messageMap.get("softVersion")).map(String.class::cast).orElse(null);
            protocolVersion = Optional.ofNullable(messageMap.get("protocolVersion")).map(String.class::cast).orElse(null);
            //换电柜状态，默认0，暂不使用
            switchCabStatus = Optional.ofNullable(String.valueOf(messageMap.get("switchCabStatus"))).map(String.class::cast).orElse("0");

        } catch (Exception e) {
            return CabResult.error("登录数据传入异常");
        }
        DeviceBaseInfoDO deviceLogin = deviceBaseInfoService.selectByDevId(devId);
        if (deviceLogin == null) {
            //插入
            DeviceBaseInfoDO deviceBaseInfoDO = new DeviceBaseInfoDO();
            deviceBaseInfoDO.setDevId(devId);
            deviceBaseInfoDO.setDevType(devType);
            deviceBaseInfoDO.setImsi(imsi);
            deviceBaseInfoDO.setHardwareVersion(hardVersion);
            deviceBaseInfoDO.setSoftwareVersion(softVersion);
            deviceBaseInfoDO.setProtocolVersion(protocolVersion);
            deviceBaseInfoService.insert(deviceBaseInfoDO);

            DeviceBatterySwapCabinetDO deviceBatterySwapCabinetDO = new DeviceBatterySwapCabinetDO();
            deviceBatterySwapCabinetDO.setDevId(devId);
            deviceBatterySwapCabinetDO.setTxnNo(txnNo);
            deviceBatterySwapCabinetDO.setCabStatus(Integer.valueOf(switchCabStatus));
            deviceBatterySwapCabinetDO.setCreateTime(LocalDateTime.now());
            deviceBatterySwapCabinetService.save(deviceBatterySwapCabinetDO);


        } else {
            //更新
            deviceLogin.setImsi(imsi);
            deviceLogin.setHardwareVersion(hardVersion);
            deviceLogin.setSoftwareVersion(softVersion);
            deviceLogin.setProtocolVersion(protocolVersion);
            deviceBaseInfoService.updateById(deviceLogin);
        }

        Long nowTime = System.currentTimeMillis();

        return CabResult.success(msgType, devId, txnNo,nowTime);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public CabResult attributeEscalation(Map<String, Object> messageMap) {
        // 变量初始化（保持原逻辑，通过工具方法安全赋值）
        List<Map<String, Object>> boxList = null;
        List<Map<String, Object>> cabinets = null;
        String devId = null;
        final Integer msgType = DeviceTcpMsgContent.ATTRIBUTE_ESCALATION_RETURN;
        String txnNo = null;
        Integer isFull = null;

        try {
            // 1. 解析顶层基础字段（devId、cabinets、txnNo、isFull）
            devId = getStringFromMap(messageMap, "devId");
            cabinets = getListMapFromMap(messageMap, "cabList");
            txnNo = getTxnNoFromMap(messageMap); // 单独处理txnNo（含默认值逻辑）
            isFull = getIntegerFromMap(messageMap, "isFull");
            isFull = Objects.isNull(isFull) ? 1 : isFull; // 原orElse(1)逻辑

            // 校验核心必填字段（避免后续循环空指针）
            if (Objects.isNull(devId)) {
                throw new IllegalArgumentException("devId（设备ID）不能为空");
            }
            if (CollectionUtils.isEmpty(cabinets)) {
                throw new IllegalArgumentException("cabList（柜体列表）不能为空或非List<Map>类型");
            }

        } catch (Exception e) {
            log.error("属性解析处理异常：devId={}", devId, e); // 补充devId和完整堆栈
            return CabResult.error("属性解析异常：" + e.getMessage());
        }

        try {
            // 2. 循环处理每个柜体数据
            for (Map<String, Object> cabinetMap : cabinets) {
                // 安全解析boxList（避免非List/List元素非Map的强转异常）
                boxList = getListMapFromMap(cabinetMap, "boxList");
                if (CollectionUtils.isEmpty(boxList)) {
                    throw new IllegalArgumentException("boxList（柜门列表）不能为空或非List<Map>类型");
                }

                // 初始化DO/ES集合（提前初始化，避免循环内重复创建）
                List<DeviceBatterySwapCabinetDoorDO> doorDoList = new ArrayList<>(boxList.size());
                List<DeviceBatterySwapCabinetDoorES> doorEsList = new ArrayList<>(boxList.size());
                LocalDateTime now = LocalDateTime.now(); // 统一获取当前时间，避免循环内重复调用

                // 3. 循环处理每个柜门数据
                for (Map<String, Object> boxMap : boxList) {
                    DeviceBatterySwapCabinetDoorDO doorDO = new DeviceBatterySwapCabinetDoorDO();
                    // 基础固定字段（非解析字段，提前赋值）
                    doorDO.setDevId(devId);
                    doorDO.setTxnNo(txnNo);
                    doorDO.setUpdateTime(now); // 统一时间，避免重复调用

                    // 4. 安全解析柜门Integer类型字段（doorId、doorSta等）
                    doorDO.setDoorId(getIntegerFromMap(boxMap, "doorId"));
                    doorDO.setDoorSta(getIntegerFromMap(boxMap, "doorSta"));
                    doorDO.setBatChgSta(getIntegerFromMap(boxMap, "batChgSta"));
                    doorDO.setBatVoltage(getIntegerFromMap(boxMap, "batVoltage"));
                    doorDO.setBatCurrent(getIntegerFromMap(boxMap, "batCurrent"));
                    doorDO.setBatSoc(getIntegerFromMap(boxMap, "batSoc"));
                    doorDO.setBatSoh(getIntegerFromMap(boxMap, "batSoh")); // 修复重复赋值问题
                    doorDO.setBatSerialNum(getIntegerFromMap(boxMap, "batSerialNum"));
                    doorDO.setDoorTemperature(getIntegerFromMap(boxMap, "doorTemperature"));
                    doorDO.setBatMosTemp(getIntegerFromMap(boxMap, "batMosTemp"));
                    doorDO.setBatTemp(getIntegerFromMap(boxMap, "batTemp"));
                    doorDO.setBatPackTemp(getIntegerFromMap(boxMap, "batPackTemp"));
                    doorDO.setBatChgDuration(getIntegerFromMap(boxMap, "batChgDuration"));
                    doorDO.setDoorEnable(getIntegerFromMap(boxMap, "doorEnable"));
                    doorDO.setBatError(getIntegerFromMap(boxMap, "batError"));
                    doorDO.setBatAlarm(getIntegerFromMap(boxMap, "batAlarm"));
                    doorDO.setChargerSta(getIntegerFromMap(boxMap, "chargerSta"));
                    doorDO.setDoorError(getIntegerFromMap(boxMap, "doorError"));
                    doorDO.setPtcSta(getIntegerFromMap(boxMap, "ptcSta"));
                    doorDO.setBatRequestVoltage(getIntegerFromMap(boxMap, "batRequestVoltage"));

                    // 5. 安全解析柜门String类型字段（batSn、unitFwVer等）
                    doorDO.setBatSn(getStringFromMap(boxMap, "batSn"));
                    doorDO.setUnitFwVer(getStringFromMap(boxMap, "unitFwVer"));

                    // 6. 特殊处理：单芯电压列表（转为逗号分隔字符串，保留原逻辑并优化安全校验）
                    doorDO.setBatSingleVoltage(parseBatSingleVoltage(boxMap));

                    // 7. 加入DO集合
                    doorDoList.add(doorDO);

                    // 8. 转换为ES实体（复用DO数据，避免重复解析）
                    DeviceBatterySwapCabinetDoorES doorEs = new DeviceBatterySwapCabinetDoorES();
                    BeanUtils.copyProperties(doorDO, doorEs);
                    doorEsList.add(doorEs);
                }

                // 9. 异步保存ES（判断非空，避免无效调用）
                if (!CollectionUtils.isEmpty(doorEsList)) {
                    esAsyncService.asyncSaveBatch(doorEsList, devId, txnNo);
                    log.info("ES柜门数据异步保存任务提交：设备ID={}, 交易号={}, 数据量={}",
                            devId, txnNo, doorEsList.size());
                }

                // 10. 批量插入/更新数据库（复用解析后的DO集合）
                deviceBatterySwapCabinetDoorService.batchInsertOrUpdate(doorDoList);

                // 11. 处理柜体DO数据（安全解析柜体字段）
                DeviceBatterySwapCabinetDO cabinetDO = new DeviceBatterySwapCabinetDO();
                // 柜体String类型字段
                cabinetDO.setCsq(getStringFromMap(cabinetMap, "csq"));
                cabinetDO.setIccid(getStringFromMap(cabinetMap, "iccid"));
                cabinetDO.setImei(getStringFromMap(cabinetMap, "imei"));
                cabinetDO.setLongitude(getStringFromMap(cabinetMap, "longitude"));
                cabinetDO.setLatitude(getStringFromMap(cabinetMap, "latitude"));
                cabinetDO.setMainSwVer(getStringFromMap(cabinetMap, "mainSwVer"));
                cabinetDO.setMainHwVer(getStringFromMap(cabinetMap, "mainHwVer"));
                cabinetDO.setUpsFwVer(getStringFromMap(cabinetMap, "upsFwVer"));
                cabinetDO.setQrCode(getStringFromMap(cabinetMap, "qrCode"));

                // 柜体Integer类型字段
                cabinetDO.setCabStatus(getIntegerFromMap(cabinetMap, "cabStatus"));
                cabinetDO.setCabVoltage(getIntegerFromMap(cabinetMap, "cabVoltage"));
                cabinetDO.setCabCurrent(getIntegerFromMap(cabinetMap, "cabCurrent"));
                cabinetDO.setCabPower(getIntegerFromMap(cabinetMap, "cabPower"));
                cabinetDO.setCabElectricity(getIntegerFromMap(cabinetMap, "cabElectricity"));
                cabinetDO.setCabIsEnable(getIntegerFromMap(cabinetMap, "cabIsEnable"));
                cabinetDO.setCabDoorNum(getIntegerFromMap(cabinetMap, "cabDoorNum"));
                cabinetDO.setAvailableBatNum48v(getIntegerFromMap(cabinetMap, "availableBatNum_48v"));
                cabinetDO.setAvailableBatNum60v(getIntegerFromMap(cabinetMap, "availableBatNum_60v"));
                cabinetDO.setAvailableBatNum72v(getIntegerFromMap(cabinetMap, "availableBatNum_72v"));
                cabinetDO.setMaxChgCurrent(getIntegerFromMap(cabinetMap, "maxChgCurrent"));
                cabinetDO.setIsWaterFP(getIntegerFromMap(cabinetMap, "isWaterFP"));
                cabinetDO.setFireProtecSta(getIntegerFromMap(cabinetMap, "fireProtecSta"));
                cabinetDO.setFireFightBatVoltage(getIntegerFromMap(cabinetMap, "fireFightBatVoltage"));
                cabinetDO.setFireFightBatCurrent(getIntegerFromMap(cabinetMap, "fireFightBatCurrent"));
                cabinetDO.setFireFightPumpCurrent(getIntegerFromMap(cabinetMap, "fireFightPumpCurrent"));
                cabinetDO.setSmokeSta(getIntegerFromMap(cabinetMap, "smokeSta"));
                cabinetDO.setWaterSta(getIntegerFromMap(cabinetMap, "waterSta"));
                cabinetDO.setCabTemperature(getIntegerFromMap(cabinetMap, "cabTemperature"));
                cabinetDO.setFanSta(getIntegerFromMap(cabinetMap, "fanSta"));
                cabinetDO.setLedSta(getIntegerFromMap(cabinetMap, "ledSta"));
                cabinetDO.setCabTmpThreshold(getIntegerFromMap(cabinetMap, "CabTmpThreshold"));
                cabinetDO.setCabVolum(getIntegerFromMap(cabinetMap, "CabVolum"));
                cabinetDO.setCabReboot(getIntegerFromMap(cabinetMap, "CabReboot"));
                cabinetDO.setSocThreshold(getIntegerFromMap(cabinetMap, "SocThreshold"));
                cabinetDO.setRumTime(getIntegerFromMap(cabinetMap, "rumTime"));
                cabinetDO.setAvailableEmptyDoorNum(getIntegerFromMap(cabinetMap, "availableEmptyDoorNum"));
                cabinetDO.setAvailableEmptyDoorNum(Objects.isNull(cabinetDO.getAvailableEmptyDoorNum()) ? 0 : cabinetDO.getAvailableEmptyDoorNum()); // 原orElse(0)逻辑

                // 柜体时间字段（特殊类型）
                cabinetDO.setOperateTime(getLocalDateTimeFromMap(messageMap, "operateTime"));

                // 柜体固定字段
                cabinetDO.setUpdateTime(now);
                cabinetDO.setTxnNo(txnNo);
                cabinetDO.setDevId(devId);

                // 12. 柜体数据库更新
                deviceBatterySwapCabinetService.updateByDevId(cabinetDO);

                // 13. 柜体ES保存
                DeviceBatterySwapCabinetES cabinetEs = new DeviceBatterySwapCabinetES();
                BeanUtils.copyProperties(cabinetDO, cabinetEs);
                esAsyncService.asyncSaveDTO(cabinetEs, devId, txnNo);
            }

        } catch (Exception e) {
            log.error("柜体/柜门数据处理异常：devId={}, txnNo={}", devId, txnNo, e); // 补充关键参数和堆栈
            return CabResult.error("数据处理异常：" + e.getMessage());
        }

        return CabResult.success(msgType, devId, txnNo);
    }


// ------------------------------ 通用工具方法（建议放在类的私有方法区） ------------------------------
    /**
     * 从Map中安全获取Integer类型值（非Integer类型返回null）
     */
    private Integer getIntegerFromMap(Map<String, Object> map, String key) {
        if (CollectionUtils.isEmpty(map) || Objects.isNull(key)) {
            return null;
        }
        Object value = map.get(key);
        return (value instanceof Integer) ? (Integer) value : null;
    }

    /**
     * 从Map中安全获取String类型值（非String类型尝试转为String，null返回null）
     */
    private String getStringFromMap(Map<String, Object> map, String key) {
        if (CollectionUtils.isEmpty(map) || Objects.isNull(key)) {
            return null;
        }
        Object value = map.get(key);
        if (Objects.isNull(value)) {
            return null;
        }
        return (value instanceof String) ? (String) value : String.valueOf(value);
    }

    /**
     * 从Map中安全获取LocalDateTime类型值（非LocalDateTime类型返回null）
     */
    private LocalDateTime getLocalDateTimeFromMap(Map<String, Object> map, String key) {
        if (CollectionUtils.isEmpty(map) || Objects.isNull(key)) {
            return null;
        }
        Object value = map.get(key);
        return (value instanceof LocalDateTime) ? (LocalDateTime) value : null;
    }

    /**
     * 从Map中安全获取List<Map>类型值（非List/List元素非Map返回null）
     */
    private List<Map<String, Object>> getListMapFromMap(Map<String, Object> map, String key) {
        if (CollectionUtils.isEmpty(map) || Objects.isNull(key)) {
            return null;
        }
        Object value = map.get(key);
        // 先判断是否为List，再判断List元素是否全为Map
        if (!(value instanceof List)) {
            log.warn("字段{}的值非List类型：{}", key, value);
            return null;
        }
        List<?> tempList = (List<?>) value;
        if (tempList.stream().anyMatch(item -> !(item instanceof Map))) {
            log.warn("字段{}的List元素含非Map类型：{}", key, tempList);
            return null;
        }
        // 安全强转（已校验元素类型）
        return tempList.stream().map(item -> (Map<String, Object>) item).collect(Collectors.toList());
    }

    /**
     * 解析单芯电压列表：转为逗号分隔字符串（保留原逻辑，优化日志提示）
     */
    private String parseBatSingleVoltage(Map<String, Object> boxMap) {
        Object voltageObj = boxMap.get("batSingleVoltage");
        if (!(voltageObj instanceof List)) {
            log.warn("单芯电压字段非List类型：{}", voltageObj);
            return null;
        }

        List<?> voltageList = (List<?>) voltageObj;
        return voltageList.stream()
                .filter(Objects::nonNull) // 过滤null元素
                .map(item -> {
                    // 尝试转为Integer
                    if (item instanceof Integer) {
                        return (Integer) item;
                    } else if (item instanceof String) {
                        try {
                            return Integer.parseInt((String) item);
                        } catch (NumberFormatException e) {
                            log.warn("单芯电压字符串无法转为整数：{}", item);
                            return null;
                        }
                    } else {
                        log.warn("单芯电压元素类型不支持：{}（类型：{}）", item, item.getClass().getSimpleName());
                        return null;
                    }
                })
                .filter(Objects::nonNull) // 过滤转换失败的元素
                .map(String::valueOf)
                .collect(Collectors.joining(","));
    }

    /**
     * 解析txnNo：优先取map值，无值则用当前时间戳（修复原String.valueOf(null)问题）
     */
    private String getTxnNoFromMap(Map<String, Object> map) {
        String txnNo = getStringFromMap(map, "txnNo");
        // 若解析结果为null或空字符串，用当前时间戳作为默认值
        return (Objects.nonNull(txnNo) && !txnNo.trim().isEmpty()) ? txnNo : String.valueOf(System.currentTimeMillis());
    }
    /**
     * 告警上报处理（修改后）
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public CabResult alarmReporting(Map<String, Object> messageMap) {
        // 变量初始化：复用工具方法安全赋值
        List<Map<String, Object>> alarmList = null; // 原rawList，重命名更清晰
        String devId = null;
        final Integer msgType = DeviceTcpMsgContent.CAB_ALARM_REPORTING_RETURN;
        String txnNo = null;

        try {
            // 1. 解析顶层基础字段（安全校验+类型判断）
            devId = getStringFromMap(messageMap, "devId");
            alarmList = getListMapFromMap(messageMap, "alarmList"); // 直接获取List<Map>，避免强转风险
            txnNo = getTxnNoFromMap(messageMap);

            // 核心字段校验（避免后续无效循环）
            if (Objects.isNull(devId)) {
                throw new IllegalArgumentException("devId（设备ID）不能为空");
            }

        } catch (Exception e) {
            log.error("告警上报-属性解析异常：devId={}", devId, e); // 打印完整堆栈+关键参数
            return CabResult.error("属性解析异常：" + e.getMessage());
        }

        // 初始化DO/ES集合
        List<DeviceAlarmDataDO> alarmDoList = new ArrayList<>();
        List<DeviceAlarmDataES> alarmEsList = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now(); // 统一获取当前时间，避免循环内重复调用

        // 2. 遍历告警列表（alarmList为空时直接跳过）
        if (!CollectionUtils.isEmpty(alarmList)) {
            for (Map<String, Object> alarmMap : alarmList) {
                DeviceAlarmDataDO alarmDataDTO = new DeviceAlarmDataDO();

                // 3. 安全解析String类型字段
                String alertId = getStringFromMap(alarmMap, "id");
                String alarmDesc = getStringFromMap(alarmMap, "alarmDesc");
                String batteryId = getStringFromMap(alarmMap, "batteryId");
                String userId = getStringFromMap(alarmMap, "userId");

                // 4. 安全解析Integer类型字段
                Integer alarmFlag = getIntegerFromMap(alarmMap, "alarmFlag");
                Integer doorId = getIntegerFromMap(alarmMap, "doorId");

                // 5. 特殊处理：alarmTime（原逻辑：Number类型转Long，保留）
                Object alarmTimeObj = alarmMap.get("alarmTime");
                Long alarmTime = (alarmTimeObj instanceof Number) ? ((Number) alarmTimeObj).longValue() : null;

                // 6. 特殊处理：txnNo（String转Long，避免NumberFormatException）
                Long txnNoLong = null;
                try {
                    txnNoLong = Objects.nonNull(txnNo) ? Long.valueOf(txnNo) : System.currentTimeMillis();
                } catch (NumberFormatException e) {
                    log.warn("告警上报-txnNo转换Long失败，使用当前时间戳：txnNo={}", txnNo);
                    txnNoLong = System.currentTimeMillis();
                }

                // 7. 赋值DO字段
                alarmDataDTO.setAlertId(Objects.nonNull(alertId) ? alertId : ""); // 原逻辑orElse("")
                alarmDataDTO.setAlarmTime(alarmTime);
                alarmDataDTO.setAlarmDesc(alarmDesc);
                alarmDataDTO.setAlarmFlag(alarmFlag);
                alarmDataDTO.setDoorId(doorId);
                alarmDataDTO.setBatteryId(batteryId);
                alarmDataDTO.setUserId(userId);
                // 公共字段
                alarmDataDTO.setDevId(devId);
                alarmDataDTO.setTxnNo(txnNoLong);
                alarmDataDTO.setCreateTime(now);

                alarmDoList.add(alarmDataDTO);

                // 8. 转换ES实体
                DeviceAlarmDataES esItem = new DeviceAlarmDataES();
                BeanUtils.copyProperties(alarmDataDTO, esItem);
                alarmEsList.add(esItem);
            }
        }

        // 9. 异步保存ES（非空判断）
        if (!CollectionUtils.isEmpty(alarmEsList)) {
            esAsyncService.asyncSaveBatch(alarmEsList, devId, txnNo);
            log.info("告警上报-ES异步保存提交：设备ID={}, 交易号={}, 数据量={}", devId, txnNo, alarmEsList.size());
        }

        // 10. 批量保存数据库（非空判断，避免无效调用）
        if (!CollectionUtils.isEmpty(alarmDoList)) {
            deviceAlarmDataService.saveBatch(alarmDoList);
        }

        return CabResult.success(msgType, devId, txnNo);
    }


    /**
     * 远程控制返回处理（修改后）
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public CabResult remoteControlReturn(Map<String, Object> messageMap) {
        // 变量初始化
        String devId = null;
        final Integer msgType = DeviceTcpMsgContent.CAB_REMOTE_CONTROL_RETURN;
        String txnNo = null;
        Integer result = 0; // 默认值0，与原逻辑一致
        List<Map<String, Object>> paramList = null;

        try {
            // 1. 解析顶层基础字段
            devId = getStringFromMap(messageMap, "devId");
            result = getIntegerFromMap(messageMap, "result");
            paramList = getListMapFromMap(messageMap, "paramList");
            txnNo = getTxnNoFromMap(messageMap);

            // 补全默认值（原逻辑orElse(0)）
            result = Objects.isNull(result) ? 0 : result;

            // 核心字段校验
            if (Objects.isNull(devId)) {
                throw new IllegalArgumentException("devId（设备ID）不能为空");
            }

        } catch (Exception e) {
            log.error("远程控制返回-属性解析异常：devId={}", devId, e);
            return CabResult.error("属性解析异常：" + e.getMessage());
        }

        try {
            // 初始化集合
            List<BatterySwapCabinetRemoteResultDO> doList = new ArrayList<>();
            List<BatterySwapCabinetRemoteResultES> esList = new ArrayList<>();
            LocalDateTime now = LocalDateTime.now(); // 统一时间

            // 2. 遍历paramList（空集合跳过）
            if (!CollectionUtils.isEmpty(paramList)) {
                for (Map<String, Object> map : paramList) {
                    BatterySwapCabinetRemoteResultDO remoteResultDO = new BatterySwapCabinetRemoteResultDO();

                    // 3. 安全解析String类型字段
                    remoteResultDO.setControlId(getStringFromMap(map, "id"));
                    remoteResultDO.setUserId(getStringFromMap(map, "userId"));
                    remoteResultDO.setValue(getStringFromMap(map, "value"));
                    remoteResultDO.setTakeBatSn(getStringFromMap(map, "take_batSn"));
                    remoteResultDO.setBatSn(getStringFromMap(map, "batSn"));
                    remoteResultDO.setLog(getStringFromMap(map, "log"));
                    remoteResultDO.setReturnBatSn(getStringFromMap(map, "return_batSn"));
                    remoteResultDO.setOp(getStringFromMap(map, "op"));

                    // 4. 安全解析Integer类型字段
                    remoteResultDO.setSpec(getIntegerFromMap(map, "spec"));
                    remoteResultDO.setTakeDoorId(getIntegerFromMap(map, "take_doorId"));
                    remoteResultDO.setTakeBatSoc(getIntegerFromMap(map, "take_batSoc"));
                    remoteResultDO.setElTime(getIntegerFromMap(map, "el_time"));
                    remoteResultDO.setDoorId(getIntegerFromMap(map, "doorId"));
                    remoteResultDO.setReturnDoorId(getIntegerFromMap(map, "return_doorId"));
                    remoteResultDO.setReturnBatSoc(getIntegerFromMap(map, "return_batSoc"));

                    // 5. 时间字段解析
                    remoteResultDO.setOperateTime(getLocalDateTimeFromMap(messageMap, "operateTime"));

                    // 6. 公共字段
                    remoteResultDO.setCreateTime(now);
                    remoteResultDO.setUpdateTime(now);
                    remoteResultDO.setTxnNo(txnNo);
                    remoteResultDO.setDevId(devId);
                    remoteResultDO.setResult(result);

                    doList.add(remoteResultDO);

                    // 7. 转换ES实体
                    BatterySwapCabinetRemoteResultES esEntity = new BatterySwapCabinetRemoteResultES();
                    BeanUtils.copyProperties(remoteResultDO, esEntity);
                    esList.add(esEntity);
                }
            }

            // 8. 批量保存数据库
            if (!CollectionUtils.isEmpty(doList)) {
                batterySwapCabinetRemoteResultService.saveBatch(doList);
            }

            // 9. 异步保存ES
            if (!CollectionUtils.isEmpty(esList)) {
                esAsyncService.asyncSaveBatch(esList, devId, txnNo);
                log.info("远程控制返回-ES异步保存提交：设备ID={}, 交易号={}, 数据量={}", devId, txnNo, esList.size());
            }

        } catch (Exception e) {
            log.error("远程控制返回-数据处理异常：devId={}, txnNo={}", devId, txnNo, e);
            return CabResult.error("数据处理异常：" + e.getMessage());
        }

        return CabResult.success(msgType, devId, txnNo);
    }


    /**
     * 通用返回处理（异步方法，修改后）
     */
    @Async("returnCommonResultExecutor")
    @Override
    public void commonReturn(Map<String, Object> messageMap) {
        // 变量初始化
        String devId = null;
        String txnNo = null;
        Integer result = 0; // 默认值0
        List<Map<String, Object>> paramList = null;

        try {
            // 1. 解析顶层基础字段
            devId = getStringFromMap(messageMap, "devId");
            result = getIntegerFromMap(messageMap, "result");
            txnNo = getTxnNoFromMap(messageMap);
            paramList = getListMapFromMap(messageMap, "paramList");

            // 补全默认值
            result = Objects.isNull(result) ? 0 : result;

        } catch (Exception e) {
            log.error("通用返回-属性解析异常：devId={}, txnNo={}", devId, txnNo, e);
            return; // 异步方法无返回值，直接退出
        }

        // 2. 遍历paramList（空集合跳过）
        if (CollectionUtils.isEmpty(paramList)) {
            log.info("通用返回-paramList为空，无需处理：devId={}, txnNo={}", devId, txnNo);
            return;
        }

        try {
            List<BatterySwapCabinetRemoteResultDO> doList = new ArrayList<>();
            LocalDateTime now = LocalDateTime.now(); // 统一时间

            for (Map<String, Object> map : paramList) {
                BatterySwapCabinetRemoteResultDO remoteResultDO = new BatterySwapCabinetRemoteResultDO();

                // 3. 安全解析String类型字段
                remoteResultDO.setControlId(getStringFromMap(map, "id"));
                remoteResultDO.setUserId(getStringFromMap(map, "userId"));
                remoteResultDO.setValue(getStringFromMap(map, "value"));
                remoteResultDO.setTakeBatSn(getStringFromMap(map, "take_batSn"));
                remoteResultDO.setBatSn(getStringFromMap(map, "batSn"));
                remoteResultDO.setLog(getStringFromMap(map, "log"));
                remoteResultDO.setReturnBatSn(getStringFromMap(map, "return_batSn"));
                remoteResultDO.setOp(getStringFromMap(map, "op"));

                // 4. 安全解析Integer类型字段
                remoteResultDO.setSpec(getIntegerFromMap(map, "spec"));
                remoteResultDO.setTakeDoorId(getIntegerFromMap(map, "take_doorId"));
                remoteResultDO.setTakeBatSoc(getIntegerFromMap(map, "take_batSoc"));
                remoteResultDO.setElTime(getIntegerFromMap(map, "el_time"));
                remoteResultDO.setDoorId(getIntegerFromMap(map, "doorId"));
                remoteResultDO.setReturnDoorId(getIntegerFromMap(map, "return_doorId"));
                remoteResultDO.setReturnBatSoc(getIntegerFromMap(map, "return_batSoc"));
                remoteResultDO.setErrorCode(getIntegerFromMap(map, "error_code")); // 新增errorCode解析

                // 5. 时间字段解析
                remoteResultDO.setOperateTime(getLocalDateTimeFromMap(messageMap, "operateTime"));

                // 6. 公共字段
                remoteResultDO.setCreateTime(now);
                remoteResultDO.setUpdateTime(now);
                remoteResultDO.setTxnNo(txnNo);
                remoteResultDO.setDevId(devId);
                remoteResultDO.setResult(result);

                doList.add(remoteResultDO);
            }

            // 7. 批量保存数据库
            if (!CollectionUtils.isEmpty(doList)) {
                batterySwapCabinetRemoteResultService.saveBatch(doList);
                log.info("通用返回-数据保存成功：设备ID={}, 交易号={}, 数据量={}", devId, txnNo, doList.size());
            }

        } catch (Exception e) {
            log.error("通用返回-数据处理异常：devId={}, txnNo={}", devId, txnNo, e);
        }
    }

    @Override
    public void setOperateTime(String cabinetNo) {
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            log.error("设置操作时间失败，此设备未绑定板卡，cabinetNo: {}", cabinetNo);
            return;
        }
        DeviceBatterySwapCabinetDO cabinetDO = new DeviceBatterySwapCabinetDO();
        cabinetDO.setDevId(devId);
        cabinetDO.setOperateTime(LocalDateTime.now());
        int rows = deviceBatterySwapStationMapper.updateByDevId(cabinetDO);
        if(rows > 0){
            log.info("设置操作时间成功，cabinetNo: {}, devId: {}", cabinetNo, devId);
        } else {
            log.error("设置操作时间失败，cabinetNo: {}, devId: {}", cabinetNo, devId);
        }
    }

    @Override
    public PageDTO<BatterySwapCabinetRemoteResultVO> remoteResultPage(RemoteResultPageQuery pageQuery) {
        Page<BatterySwapCabinetRemoteResultDO> page = new Page<>(
                pageQuery.getPageNum(),
                pageQuery.getPageSize()
        );
        if(pageQuery.getOrders() != null){
            List<OrderItem> orders = pageQuery.getOrders().stream()
                    .map(order -> new OrderItem(order.getColumn(), order.isAsc()))
                    .collect(Collectors.toList());
            page.setOrders(orders);
        }
        page.setSearchCount(pageQuery.getSearchCount());


        LambdaQueryWrapper<BatterySwapCabinetRemoteResultDO> lqw = new LambdaQueryWrapper<>();
        if (pageQuery.getStartTime() != null && pageQuery.getEndTime() != null) {
            lqw.between(BatterySwapCabinetRemoteResultDO::getCreateTime, pageQuery.getStartTime(), pageQuery.getEndTime());
        } else if (pageQuery.getStartTime() != null) {
            lqw.ge(BatterySwapCabinetRemoteResultDO::getCreateTime, pageQuery.getStartTime());
        } else if (pageQuery.getEndTime() != null) {
            lqw.le(BatterySwapCabinetRemoteResultDO::getCreateTime, pageQuery.getEndTime());
        }

        if(pageQuery.getDevId() != null){
            lqw.eq(BatterySwapCabinetRemoteResultDO::getDevId, pageQuery.getDevId());
        }
        if(pageQuery.getDoorId() != null){
            lqw.eq(BatterySwapCabinetRemoteResultDO::getDoorId, pageQuery.getDoorId());
        }
        if(pageQuery.getControlId() != null){
            lqw.eq(BatterySwapCabinetRemoteResultDO::getControlId, pageQuery.getControlId());
        }
        if(pageQuery.getOp() != null){
            lqw.eq(BatterySwapCabinetRemoteResultDO::getOp, pageQuery.getOp());
        }
        if(pageQuery.getResult() != null){
            lqw.eq(BatterySwapCabinetRemoteResultDO::getResult, pageQuery.getResult());
        }

        // 分页查询
        Page<BatterySwapCabinetRemoteResultDO> resultPage = batterySwapCabinetRemoteResultMapper.selectPage(page, lqw);
        // 转换为VO对象
        List<BatterySwapCabinetRemoteResultVO> records = resultPage.getRecords().stream().map(doItem -> {
            BatterySwapCabinetRemoteResultVO vo = new BatterySwapCabinetRemoteResultVO();
            BeanUtils.copyProperties(doItem, vo);
            return vo;
        }).collect(Collectors.toList());

        // 转换为PageDTO返回
        PageDTO<BatterySwapCabinetRemoteResultVO> pageDTO = new PageDTO<>(
                pageQuery.getPageNum(),
                pageQuery.getPageSize(),
                resultPage.getTotal(),
                records
        );
        pageDTO.setSearchCount(pageQuery.getSearchCount());
        if (resultPage.getOrders() != null) {
            List<com.xyy.dto.OrderItem> orderItems = resultPage.getOrders().stream()
                    .map(orderItem -> new com.xyy.dto.OrderItem(orderItem.getColumn(), orderItem.isAsc()))
                    .collect(Collectors.toList());
            pageDTO.setOrders(orderItems);
        }
        return pageDTO;
    }

    @Override
    public int setMemList(List<String> devIds, String memberOf) {
        UpdateWrapper<DeviceBatterySwapCabinetDO> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("member_of", memberOf)
                .in("dev_id", devIds);

        return deviceBatterySwapStationMapper.update(null, updateWrapper);
    }

    @Override
    public CabResult handleBackupHeartbeat(Map<String, Object> messageMap) {
        // 变量初始化
        String devId = null;
        final Integer msgType = DeviceTcpMsgContent.BACKUP_HEARTBEAT_RETURN;
        String txnNo = null;
        Integer result = 0;
        List<Map<String, Object>> paramList = null;

        try {
            devId = getStringFromMap(messageMap, "devId");
            txnNo = getTxnNoFromMap(messageMap);

            if (Objects.isNull(devId)) {
                throw new IllegalArgumentException("devId（设备ID）不能为空");
            }

        } catch (Exception e) {
            log.error("心跳上报属性解析异常：devId={}", devId, e);
            return CabResult.error("属性解析异常：" + e.getMessage());
        }


        return CabResult.heartSuccess(msgType, devId, txnNo);
    }


    @Override
    public Result<String> remoteControl(BatterySwapCabinetRemoteControlCmd cmd) {

        //发过来的是机柜编码
        String cabinetNo = cmd.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("远程控制失败，此设备未绑定板卡") ;
        }

        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_MAIN.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("远程控制失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("远程控制失败，此设备未连接");
        }
        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardRemoteControl(deviceIp, cmd);
        }

        //将机柜编码改成板卡devId
//        CabRemoteCmd cabCmd = new CabRemoteCmd();
//        BeanUtils.copyProperties(cmd, cabCmd);
//        cabCmd.setParamList(cmd.getParamList());
//        cabCmd.setDevId(devId);
        cmd.setDevId(devId);
        cmd.setCabinetNo(null);
        // Netty推送TCP JSON消息
        boolean pushSuccess = mainChannelManager.pushToDevice(devId, JSON.toJSONString(cmd));
        if (!pushSuccess) {
            log.warn("设备推送失败，设备可能未连接: {}", devId);
            return ResultHelper.exception("远程控制失败，设备连接异常");
        }

        return ResultHelper.success("控制指令下发成功");
    }


    @Override
    public Result<String> configQuery(ConfigQuery configQuery) {
        //发过来的是机柜编码
        String cabinetNo = configQuery.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("配置查询失败，此设备未绑定板卡") ;
        }

        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_MAIN.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("配置查询失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("配置查询失败，此设备未连接");
        }
        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardConfigQuery(deviceIp, configQuery);
        }

        //将机柜编码改成板卡devId
        configQuery.setDevId(devId);
        configQuery.setCabinetNo(null);
        // Netty推送TCP JSON消息
        boolean pushSuccess = mainChannelManager.pushToDevice(devId, JSON.toJSONString(configQuery));
        if (!pushSuccess) {
            log.warn("配置查询失败，设备可能未连接: {}", devId);
            return ResultHelper.exception("查询配置失败,查询配置异常");
        }
        return ResultHelper.success("查询配置指令下发成功");
    }


    @Override
    public Result<String> otaUpgrade(OTAUpgradeCmd otaUpgradeCmd) {
        //发过来的是机柜编码
        String cabinetNo = otaUpgradeCmd.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("OTA升级失败，此设备未绑定板卡") ;
        }
        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_MAIN.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("OTA升级失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("OTA升级失败，此设备未连接");
        }
        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardOtaUpgrade(deviceIp, otaUpgradeCmd);
        }

        //将机柜编码改成板卡devId
        otaUpgradeCmd.setDevId(devId);
        otaUpgradeCmd.setCabinetNo(null);
        boolean pushSuccess = mainChannelManager.pushToDevice(devId, JSON.toJSONString(otaUpgradeCmd));
        if (!pushSuccess) {
            return ResultHelper.exception("ota升级失败，此设备id未连接");
        }
        return ResultHelper.success("ota升级指令下发成功");
    }

    @Override
    public Result<String> backupServerCmd(BackupServerCmd backupServerCmd) {
        //发过来的是机柜编码
        String cabinetNo = backupServerCmd.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("备份服务器指令失败，此设备未绑定板卡") ;
        }
        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("备份服务器指令下发失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("备份服务器指令下发失败，此设备未连接");
        }

        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardBackupServer(deviceIp, backupServerCmd);
        }

        //将机柜编码改成板卡devId
        backupServerCmd.setDevId(devId);
        backupServerCmd.setCabinetNo(null);
        boolean pushSuccess = mainChannelManager.pushToDevice(devId, JSON.toJSONString(backupServerCmd));
        if (!pushSuccess) {
            return ResultHelper.exception("备份服务器指令下发失败，此设备id未连接");
        }
        return ResultHelper.success("备份服务器指令下发成功");
    }


    /**
     * @author JIA BOYAN
     * @description: 新分页查询机柜列表
     * @param pageQuery
     * @return
     */
    @Override
    public PageDTO<BatterySwapCabinetVo> pageCabinetList(CabinetPageQuery pageQuery) {
        Page<DeviceBatterySwapCabinetDO> page = new Page<>(
                pageQuery.getPageNum(),
                pageQuery.getPageSize()
        );
        page.setOrders(pageQuery.getOrders());
        page.setSearchCount(pageQuery.getSearchCount());

        QueryWrapper<DeviceBatterySwapCabinetDO> queryWrapper = new QueryWrapper<>();
        if (pageQuery.getStartTime() != null && pageQuery.getEndTime() != null) {
            queryWrapper.between("update_Time", pageQuery.getStartTime(), pageQuery.getEndTime());
        } else if (pageQuery.getStartTime() != null) {
            queryWrapper.ge("update_Time", pageQuery.getStartTime());
        } else if (pageQuery.getEndTime() != null) {
            queryWrapper.le("update_Time", pageQuery.getEndTime());
        }


        Page<DeviceBatterySwapCabinetDO> cabinetPage = null;

        if (StringUtils.isNotBlank(pageQuery.getCabinetNo())) {
            String mainboardNo = mainboardCabinetBindService.getMainboardIdByCabinetNo(pageQuery.getCabinetNo());

            if (mainboardNo == null) {
                return new PageDTO<>(pageQuery.getPageNum(), pageQuery.getPageSize(), 0, Collections.emptyList());
            }

            String queryMainBoardNo = pageQuery.getMainBoardNo();
            if (StringUtils.isNotBlank(queryMainBoardNo)) {
                // 主板号匹配时才查询
                if (mainboardNo.equals(queryMainBoardNo)) {
                    queryWrapper
                            .eq("dev_id", queryMainBoardNo);
                    cabinetPage = deviceBatterySwapStationMapper.selectPage(page, queryWrapper);
                    List<BatterySwapCabinetVo> list = ConvertorHelper.convert(cabinetPage.getRecords(), BatterySwapCabinetVo.class);
                    for(BatterySwapCabinetVo batterySwapCabinetVo:list){
                        batterySwapCabinetVo.setMainBoardNo(mainboardNo);
                        batterySwapCabinetVo.setCabinetNo(pageQuery.getCabinetNo());
                    }
                    PageDTO<BatterySwapCabinetVo> pageDTO = new PageDTO<>(pageQuery.getPageNum(),pageQuery.getPageSize(), cabinetPage.getTotal(), list);
                    pageDTO.setSearchCount(pageQuery.getSearchCount());

                    if(cabinetPage.getOrders()!=null){
                        List<com.xyy.dto.OrderItem> orderItems = cabinetPage.getOrders()
                                .stream()
                                .map(orderItem -> new com.xyy.dto.OrderItem(orderItem.getColumn(), orderItem.isAsc()))
                                .collect(Collectors.toList());
                        pageDTO.setOrders(orderItems);
                    }
                    return pageDTO;


                } else {
                    // 主板号不匹配时返回空结果
                    return new PageDTO<>(pageQuery.getPageNum(), pageQuery.getPageSize(), 0, Collections.emptyList());
                }
            } else {

                queryWrapper
                        .eq("dev_id", mainboardNo);
                cabinetPage = deviceBatterySwapStationMapper.selectPage(page, queryWrapper);

                List<BatterySwapCabinetVo> list = ConvertorHelper.convert(cabinetPage.getRecords(), BatterySwapCabinetVo.class);
                for(BatterySwapCabinetVo batterySwapCabinetVo:list){
                    batterySwapCabinetVo.setMainBoardNo(mainboardNo);
                    batterySwapCabinetVo.setCabinetNo(pageQuery.getCabinetNo());
                }
                PageDTO<BatterySwapCabinetVo> pageDTO = new PageDTO<>(pageQuery.getPageNum(),pageQuery.getPageSize(), cabinetPage.getTotal(), list);
                pageDTO.setSearchCount(pageQuery.getSearchCount());

                if(cabinetPage.getOrders()!=null){
                    List<com.xyy.dto.OrderItem> orderItems = cabinetPage.getOrders()
                            .stream()
                            .map(orderItem -> new com.xyy.dto.OrderItem(orderItem.getColumn(), orderItem.isAsc()))
                            .collect(Collectors.toList());
                    pageDTO.setOrders(orderItems);
                }
                return pageDTO;
            }
        }
        // 仅处理主板号查询条件
        else if (StringUtils.isNotBlank(pageQuery.getMainBoardNo())) {
            queryWrapper.like("dev_id", pageQuery.getMainBoardNo());
            cabinetPage = deviceBatterySwapStationMapper.selectPage(page, queryWrapper);
            List<BatterySwapCabinetVo> list = new ArrayList<>();
            for(DeviceBatterySwapCabinetDO deviceBatterySwapCabinetDO:cabinetPage.getRecords()){
                BatterySwapCabinetVo batterySwapCabinetVo = new BatterySwapCabinetVo();
                BeanUtils.copyProperties(deviceBatterySwapCabinetDO,batterySwapCabinetVo);
                batterySwapCabinetVo.setMainBoardNo(deviceBatterySwapCabinetDO.getDevId());
                String cabinetNo=mainboardCabinetBindService.getCabinetNoByMainboardNo(batterySwapCabinetVo.getMainBoardNo());
                if(cabinetNo!=null){
                    batterySwapCabinetVo.setCabinetNo(cabinetNo);
                }
                list.add(batterySwapCabinetVo);
            }
            PageDTO<BatterySwapCabinetVo> pageDTO = new PageDTO<>(pageQuery.getPageNum(),pageQuery.getPageSize(), cabinetPage.getTotal(), list);
            pageDTO.setSearchCount(pageQuery.getSearchCount());

            if(cabinetPage.getOrders()!=null){
                List<com.xyy.dto.OrderItem> orderItems = cabinetPage.getOrders()
                        .stream()
                        .map(orderItem -> new com.xyy.dto.OrderItem(orderItem.getColumn(), orderItem.isAsc()))
                        .collect(Collectors.toList());
                pageDTO.setOrders(orderItems);
            }

            return pageDTO;

        }
        else {
            cabinetPage = deviceBatterySwapStationMapper.selectPage(page, queryWrapper);
            List<BatterySwapCabinetVo> list = new ArrayList<>();
            for(DeviceBatterySwapCabinetDO deviceBatterySwapCabinetDO:cabinetPage.getRecords()){
                BatterySwapCabinetVo batterySwapCabinetVo = new BatterySwapCabinetVo();
                BeanUtils.copyProperties(deviceBatterySwapCabinetDO,batterySwapCabinetVo);
                batterySwapCabinetVo.setMainBoardNo(deviceBatterySwapCabinetDO.getDevId());
                String cabinetNo=mainboardCabinetBindService.getCabinetNoByMainboardNo(batterySwapCabinetVo.getMainBoardNo());
                if(cabinetNo!=null){
                    batterySwapCabinetVo.setCabinetNo(cabinetNo);
                }
                list.add(batterySwapCabinetVo);
            }

            PageDTO<BatterySwapCabinetVo> pageDTO = new PageDTO<>(pageQuery.getPageNum(),pageQuery.getPageSize(), cabinetPage.getTotal(), list);
            pageDTO.setSearchCount(pageQuery.getSearchCount());

            if(cabinetPage.getOrders()!=null){
                List<com.xyy.dto.OrderItem> orderItems = cabinetPage.getOrders()
                        .stream()
                        .map(orderItem -> new com.xyy.dto.OrderItem(orderItem.getColumn(), orderItem.isAsc()))
                        .collect(Collectors.toList());
                pageDTO.setOrders(orderItems);
            }

            return pageDTO;

        }
    }


    @Override
    public PageDTO<BatterySwapCabinetVo> pageSwapCabinetList(CabinetPageQuery pageQuery) {
        // 1. 构建分页对象
        Page<BatterySwapCabinetVo> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());

        // 关键修正：处理排序字段，为update_time添加表别名c.
        List<OrderItem> orders = pageQuery.getOrders();
        if (orders != null && !orders.isEmpty()) {
            List<OrderItem> newOrders = new ArrayList<>();
            for (OrderItem order : orders) {
                // 如果排序字段是update_time，添加表别名c.
                if ("update_time".equals(order.getColumn())) {
                    newOrders.add(new OrderItem("c.update_time", order.isAsc()));
                } else {
                    // 其他字段保持不变（若有其他可能冲突的字段，需同样处理）
                    newOrders.add(order);
                }
            }
            page.setOrders(newOrders);
        }

        page.setSearchCount(pageQuery.getSearchCount());

        // 2. 构建连表查询条件
        QueryWrapper<BatterySwapCabinetVo> queryWrapper = new QueryWrapper<>();

        // 时间范围条件
        if (pageQuery.getStartTime() != null && pageQuery.getEndTime() != null) {
            queryWrapper.between("c.update_time", pageQuery.getStartTime(), pageQuery.getEndTime());
        } else if (pageQuery.getStartTime() != null) {
            queryWrapper.ge("c.update_time", pageQuery.getStartTime());
        } else if (pageQuery.getEndTime() != null) {
            queryWrapper.le("c.update_time", pageQuery.getEndTime());
        }

        // 柜子编号查询（关联绑定表）
        if (StringUtils.isNotBlank(pageQuery.getCabinetNo())) {
            queryWrapper.like("b.cabinet_no", pageQuery.getCabinetNo());
        }

        // 主板号查询（换电柜表）
        if (StringUtils.isNotBlank(pageQuery.getMainBoardNo())) {
            queryWrapper.like("c.dev_id", pageQuery.getMainBoardNo());
        }

        // 查询地区site_id
        if(pageQuery.getSiteId()!=null){
            queryWrapper.eq("c.site_id",pageQuery.getSiteId());
        }

        // 查询会员
        if(StringUtils.isNotBlank(pageQuery.getMemberOf())){
            queryWrapper.eq("c.member_of",pageQuery.getMemberOf());
        }

        // 3. 执行连表分页查询
        Page<BatterySwapCabinetVo> resultPage = deviceBatterySwapStationMapper.selectPageWithBind(page, queryWrapper);

        // 4. 转换为PageDTO返回
        PageDTO<BatterySwapCabinetVo> pageDTO = new PageDTO<>(
                pageQuery.getPageNum(),
                pageQuery.getPageSize(),
                resultPage.getTotal(),
                resultPage.getRecords()
        );
        pageDTO.setSearchCount(pageQuery.getSearchCount());
        if (resultPage.getOrders() != null) {
            List<com.xyy.dto.OrderItem> orderItems = resultPage.getOrders().stream()
                    .map(orderItem -> new com.xyy.dto.OrderItem(orderItem.getColumn(), orderItem.isAsc()))
                    .collect(Collectors.toList());
            pageDTO.setOrders(orderItems);
        }
        return pageDTO;
    }

    @Override
    public PageDTO<UniSwapCabinetVo> uniPageSwapCabinetList(CabinetUniPageQuery pageQuery) {
        // 1. 构建分页对象
        Page<UniSwapCabinetVo> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());

        if(pageQuery.getOrders() != null){
            List<OrderItem> orders = pageQuery.getOrders().stream()
                    .map(order -> {
                        String column = order.getColumn();
                        if ("update_time".equals(column)) {
                            column = "c.update_time";
                        }
                        return new OrderItem(column, order.isAsc());
                    })
                    .collect(Collectors.toList());
            if(!orders.isEmpty()){
                page.setOrders(orders);
            }
        }

        page.setSearchCount(pageQuery.getSearchCount());

        // 2. 构建连表查询条件
        QueryWrapper<UniSwapCabinetVo> queryWrapper = new QueryWrapper<>();

        queryWrapper.isNotNull("c.dev_id")
                    .isNotNull("b.cabinet_no")
                    .ne("b.cabinet_no", "");

        // 时间范围条件
        if (pageQuery.getStartTime() != null && pageQuery.getEndTime() != null) {
            queryWrapper.between("c.update_time", pageQuery.getStartTime(), pageQuery.getEndTime());
        } else if (pageQuery.getStartTime() != null) {
            queryWrapper.ge("c.update_time", pageQuery.getStartTime());
        } else if (pageQuery.getEndTime() != null) {
            queryWrapper.le("c.update_time", pageQuery.getEndTime());
        }

        // 柜子编号查询（关联绑定表）
        if (StringUtils.isNotBlank(pageQuery.getCabinetNo())) {
            queryWrapper.like("b.cabinet_no", pageQuery.getCabinetNo());
        }

        // 主板号查询（换电柜表）
        if (StringUtils.isNotBlank(pageQuery.getMainBoardNo())) {
            queryWrapper.like("c.dev_id", pageQuery.getMainBoardNo());
        }

        if(StringUtils.isNotEmpty(pageQuery.getCabStatus())){
            queryWrapper.eq("c.cabStatus", pageQuery.getCabStatus());
        }

        if(pageQuery.getCabIsEnable() != null){
            queryWrapper.eq("c.cabIsEnable", pageQuery.getCabIsEnable());
        }

        // 查询地区site_id
        if(pageQuery.getSiteId()!=null){
            queryWrapper.eq("c.site_id",pageQuery.getSiteId());
        }

        if(StringUtils.isNotBlank(pageQuery.getMemberOf())){
            queryWrapper.eq("c.member_of",pageQuery.getMemberOf());
        }

        // 3. 执行连表分页查询
        Page<UniSwapCabinetVo> resultPage = deviceBatterySwapStationMapper.selectUniPageWithBind(page, queryWrapper);

        // 4. 转换为PageDTO返回
        PageDTO<UniSwapCabinetVo> pageDTO = new PageDTO<>(
                pageQuery.getPageNum(),
                pageQuery.getPageSize(),
                resultPage.getTotal(),
                resultPage.getRecords()
        );
        pageDTO.setSearchCount(pageQuery.getSearchCount());
        if (resultPage.getOrders() != null) {
            List<com.xyy.dto.OrderItem> orderItems = resultPage.getOrders().stream()
                    .map(orderItem -> new com.xyy.dto.OrderItem(orderItem.getColumn(), orderItem.isAsc()))
                    .collect(Collectors.toList());
            pageDTO.setOrders(orderItems);
        }
        return pageDTO;
    }

    @Override
    public Boolean setSiteId(String mainboardNo, Integer siteId) {
        if (StringUtils.isBlank(mainboardNo) || siteId == null) {
            log.warn("设置设备站点ID失败，参数不完整：mainboardNo={}, siteId={}", mainboardNo, siteId);
            return false;
        }

        UpdateWrapper<DeviceBatterySwapCabinetDO> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("dev_id", mainboardNo)
                .set("site_id", siteId);

        boolean result = deviceBatterySwapCabinetService.update(updateWrapper);

        if (result) {
            log.info("设置设备站点ID成功：mainboardNo={}, siteId={}", mainboardNo, siteId);
        } else {
            log.warn("设置设备站点ID失败，未找到对应设备：mainboardNo={}, siteId={}", mainboardNo, siteId);
        }

        return result;
    }

    @Override
    public List<CabMapVo> cabMap() {
        List<CabMapVo> result = deviceBatterySwapStationMapper.cabMap();
        if (result != null && !result.isEmpty()) {
            return result;
        }
        return List.of();
    }

    @Override
    public BatterySwapCabinetVo getVoByCabinetNo(String cabinetNo) {
        String mainboardIdByCabinetNo = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if( mainboardIdByCabinetNo == null||mainboardIdByCabinetNo.isEmpty()){
            return null;
        }


        QueryWrapper<DeviceBatterySwapCabinetDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("dev_id", mainboardIdByCabinetNo);
        DeviceBatterySwapCabinetDO deviceBatterySwapCabinetDO = deviceBatterySwapStationMapper.selectOne(queryWrapper);
        if(deviceBatterySwapCabinetDO == null){
            return null;
        }
        BatterySwapCabinetVo batterySwapCabinetVo=new BatterySwapCabinetVo();
        BeanUtils.copyProperties(deviceBatterySwapCabinetDO,batterySwapCabinetVo);
        batterySwapCabinetVo.setCabinetNo(cabinetNo);
        batterySwapCabinetVo.setMainBoardNo(mainboardIdByCabinetNo);

        QueryWrapper<DeviceBatterySwapCabinetDoorDO> queryWrapper1 = new QueryWrapper<>();
        queryWrapper1.eq("dev_id", mainboardIdByCabinetNo);
        List<DeviceBatterySwapCabinetDoorDO> deviceBatterySwapCabinetDoorDOList = deviceBatterySwapCabinetDoorMapper.selectList(queryWrapper1);
        if(deviceBatterySwapCabinetDoorDOList!=null){
            batterySwapCabinetVo.setDoorList(deviceBatterySwapCabinetDoorDOList);
        }

        return batterySwapCabinetVo;
    }

    @Override
    public Result<String> setTenantCode(TenantCodeCmd tenantCodeCmd) {
        // 校验 mainboardNo 是否存在
        DeviceBatterySwapCabinetDO db = deviceBatterySwapCabinetService.lambdaQuery()
                .eq(DeviceBatterySwapCabinetDO::getDevId, tenantCodeCmd.getMainboardNo())
                .one();
        if(db == null){
            return ResultHelper.exception("设置租户编码失败，设备不存在");
        }
        // 校验 code 是否存在
        if(!entityGateway.checkTenantCodeExists(tenantCodeCmd.getTenantCode())){
            return ResultHelper.exception("设置租户编码失败，租户编码不存在");
        }

        DeviceBatterySwapCabinetDO save = new DeviceBatterySwapCabinetDO();
        save.setId(db.getId());
        save.setTenantCode(tenantCodeCmd.getTenantCode());
        deviceBatterySwapCabinetService.updateById(save);
        return ResultHelper.success();
    }


    @Override
    public Result<String> backupAttribute(BackupAttriCmd backupAttriCmd) {
        //发过来的是机柜编码
        String cabinetNo = backupAttriCmd.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("备份服务器属性上报指令失败，此设备未绑定板卡") ;
        }
        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("备份服务器属性上报指令下发失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("备份服务器属性上报指令下发失败，此设备未连接");
        }

        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardBackupAttri(deviceIp, backupAttriCmd);
        }

        //将机柜编码改成板卡devId
        backupAttriCmd.setDevId(devId);
        backupAttriCmd.setCabinetNo(null);
        boolean pushSuccess = mainChannelManager.pushToDevice(devId, JSON.toJSONString(backupAttriCmd));
        if (!pushSuccess) {
            return ResultHelper.exception("备份服务器属性上报指令下发失败，此设备id未连接");
        }
        return ResultHelper.success("备份服务器属性上报指令下发成功");
    }

    @Override
    public Result<String> setSystemParam(SetSystemParamCmd setSystemParamCmd) {
        //发过来的是机柜编码
        String cabinetNo = setSystemParamCmd.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("设置系统参数失败，此设备未绑定板卡") ;
        }
        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_MAIN.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("设置系统参数指令下发失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("设置系统参数指令下发失败，此设备未连接");
        }

        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardSetSystemParam(deviceIp, setSystemParamCmd);
        }

        //将机柜编码改成板卡devId
        setSystemParamCmd.setDevId(devId);
        setSystemParamCmd.setCabinetNo(null);
        boolean pushSuccess = mainChannelManager.pushToDevice(devId, JSON.toJSONString(setSystemParamCmd));
        if (!pushSuccess) {
            return ResultHelper.exception("设置系统参数指令下发失败，此设备id未连接");
        }
        return ResultHelper.success("设置系统参数指令下发成功");
    }

    @Override
    public Result<String> backupSetSystemParam(SetSystemParamCmd setSystemParamCmd) {
        //发过来的是机柜编码
        String cabinetNo = setSystemParamCmd.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("备份服务器设置系统参数失败，此设备未绑定板卡") ;
        }
        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("备份服务器设置系统指令下发失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("备份服务器设置系统指令下发失败，此设备未连接");
        }

        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardBackupSetSystemParam(deviceIp, setSystemParamCmd);
        }

        //将机柜编码改成板卡devId
        setSystemParamCmd.setDevId(devId);
        setSystemParamCmd.setCabinetNo(null);
        boolean pushSuccess = backupChannelManager.pushToDevice(devId, JSON.toJSONString(setSystemParamCmd));
        if (!pushSuccess) {
            return ResultHelper.exception("备份服务器设置系统指令下发失败，此设备id未连接");
        }
        return ResultHelper.success("备份服务器设置系统指令下发成功");
    }

    @Override
    public Result<String> bpRemoteControl(BatterySwapCabinetRemoteControlCmd batterySwapCabinetRemoteControlCmd) {
        //发过来的是机柜编码
        String cabinetNo = batterySwapCabinetRemoteControlCmd.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("备份服务器远程控制失败，此设备未绑定板卡") ;
        }
        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("备份服务器远程控制指令下发失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("备份服务器远程控制指令下发失败，此设备未连接");
        }

        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardBackupRemoteControl(deviceIp, batterySwapCabinetRemoteControlCmd);
        }

        //将机柜编码改成板卡devId
        batterySwapCabinetRemoteControlCmd.setDevId(devId);
        batterySwapCabinetRemoteControlCmd.setCabinetNo(null);
        boolean pushSuccess = backupChannelManager.pushToDevice(devId, JSON.toJSONString(batterySwapCabinetRemoteControlCmd));
        if (!pushSuccess) {
            return ResultHelper.exception("备份服务器远程控制指令下发失败，此设备id未连接");
        }
        return ResultHelper.success("备份服务器远程控制指令下发成功");
    }

    @Override
    public Result<String> bpConfigQuery(ConfigQuery configQuery) {
        //发过来的是机柜编码
        String cabinetNo = configQuery.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("备份服务器配置查询失败，此设备未绑定板卡") ;
        }
        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("备份服务器配置查询指令下发失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("备份服务器配置查询指令下发失败，此设备未连接");
        }

        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardBackupConfigQuery(deviceIp, configQuery);
        }

        //将机柜编码改成板卡devId
        configQuery.setDevId(devId);
        configQuery.setCabinetNo(null);
        boolean pushSuccess = backupChannelManager.pushToDevice(devId, JSON.toJSONString(configQuery));
        if (!pushSuccess) {
            return ResultHelper.exception("备份服务器配置查询指令下发失败，此设备id未连接");
        }
        return ResultHelper.success("备份服务器配置查询指令下发成功");
    }

    @Override
    public Result<String> backupOtaUpgrade(OTAUpgradeCmd otaUpgradeCmd) {        //发过来的是机柜编码
        String cabinetNo = otaUpgradeCmd.getCabinetNo();

        //转成板卡dev_id
        String devId = mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNo);
        if(devId == null || devId.isEmpty()){
            return ResultHelper.exception("备份服务器OTA升级下发失败，此设备未绑定板卡") ;
        }
        String devIdChannelKey = DeviceRedisKey.DEVICE_ID_CHANNEL_BACKUP.format(devId);

        // 获取设备IP并检查连接状态
        String deviceIp = redisMapper.get(devIdChannelKey);
        if (deviceIp == null) {
            log.warn("备份服务器OTA升级指令下发失败，设备ID未连接: {}", devId);
            return ResultHelper.exception("备份服务器OTA升级指令下发失败，此设备未连接");
        }

        // 处理跨服务器转发逻辑
        if (!deviceIp.equals(serverIpAddress.getIpAddress())) {
            return forwardBackupOtaUpgrade(deviceIp, otaUpgradeCmd);
        }

        //将机柜编码改成板卡devId
        otaUpgradeCmd.setDevId(devId);
        otaUpgradeCmd.setCabinetNo(null);
        boolean pushSuccess = backupChannelManager.pushToDevice(devId, JSON.toJSONString(otaUpgradeCmd));
        if (!pushSuccess) {
            return ResultHelper.exception("备份服务器OTA升级指令下发失败，此设备id未连接");
        }
        return ResultHelper.success("备份服务器OTA升级指令下发成功");
    }


    private Result<String> forwardSetSystemParam(String targetIp, SetSystemParamCmd setSystemParamCmd) {
        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("远程控制失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/main/remoteControl",
                    HttpMethod.POST,
                    new HttpEntity<>(setSystemParamCmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("远程控制失败，无响应内容");
            } else {
                log.error("远程调用失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("远程控制失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("远程调用异常: {}", e.getMessage(), e);
            return ResultHelper.exception("远程控制失败，网络通信异常");
        }

    }





    @Override
    public DeviceBatterySwapCabinetDO getByCabinetNo(CabinetNOQuery cabinetNOQuery) {
        return deviceBatterySwapStationMapper.selectOne(new QueryWrapper<DeviceBatterySwapCabinetDO>().eq("dev_id", mainboardCabinetBindService.getMainboardIdByCabinetNo(cabinetNOQuery.getCabinetNo())));
    }

    @Override
    public BatterySwapCabinetVo getBatterySwapDetailByMainboardId(CabinetMainboardNoRequest cabinetMainboardNoRequest) {
        String mainboardNo = cabinetMainboardNoRequest.getMainboardNo();
        DeviceBatterySwapCabinetDO deviceBatterySwapCabinetDO = deviceBatterySwapStationMapper.selectOne(new QueryWrapper<DeviceBatterySwapCabinetDO>().eq("dev_id", mainboardNo));


        BatterySwapCabinetVo batterySwapCabinetVo=new BatterySwapCabinetVo();
        BeanUtils.copyProperties(deviceBatterySwapCabinetDO,batterySwapCabinetVo);

        String cabinetNo=mainboardCabinetBindService.getCabinetNoByMainboardNo(mainboardNo);
        List<DeviceBatterySwapCabinetDoorDO> deviceBatterySwapCabinetDoorDOList = deviceBatterySwapCabinetDoorMapper.selectList(new QueryWrapper<DeviceBatterySwapCabinetDoorDO>().eq("dev_id", mainboardNo));
        if(deviceBatterySwapCabinetDoorDOList!=null){
            batterySwapCabinetVo.setDoorList(deviceBatterySwapCabinetDoorDOList);
        }
        if(cabinetNo!=null){
            batterySwapCabinetVo.setCabinetNo(cabinetNo);
        }
        batterySwapCabinetVo.setMainBoardNo(mainboardNo);

        return batterySwapCabinetVo;
    }

    @Override
    public List<CabinetSimpleCo> getCabinetSimpleCo() {
        List<DeviceBatterySwapCabinetDO> deviceBatterySwapCabinetDOList = deviceBatterySwapStationMapper.selectList(new QueryWrapper<DeviceBatterySwapCabinetDO>());
        return deviceBatterySwapCabinetDOList.stream()
                .map(deviceBatterySwapCabinetDO -> {
                    CabinetSimpleCo cabinetSimpleCo = new CabinetSimpleCo();
                    cabinetSimpleCo.setMainBoardNo(deviceBatterySwapCabinetDO.getDevId());
                    cabinetSimpleCo.setLongitude(deviceBatterySwapCabinetDO.getLongitude());
                    cabinetSimpleCo.setLatitude(deviceBatterySwapCabinetDO.getLatitude());
                    return cabinetSimpleCo;
                })
                .collect(Collectors.toCollection(ArrayList::new));
    }

    @Override
    public void export(CabinetPageQuery pageQuery, HttpServletResponse response) {
        PageDTO<BatterySwapCabinetVo> batterySwapCabinetVoPageDTO = pageSwapCabinetList(pageQuery);
        AtomicLong index = new AtomicLong(1L);
        List<BatterySwapCabinetExportVo> list = Optional.ofNullable(batterySwapCabinetVoPageDTO.getList())
                .map(records -> records.stream()
                        .map(record -> {
                            BatterySwapCabinetExportVo exportVo = new BatterySwapCabinetExportVo();
                            BeanUtils.copyProperties(record, exportVo);
                            exportVo.setIndex(index.getAndIncrement());
                            return exportVo;
                        })
                        .collect(Collectors.toList())
                ).orElse(Collections.emptyList());
        try {
            ExcelUtils.exportExcel(list,  "机柜列表", "Sheet1", BatterySwapCabinetExportVo.class, "CabinetExport", true, response);
        } catch (Exception e) {
            log.error("机柜列表导出失败：{}", e);
            throw new BizException(ManagementMsgCode.FILE_PARSE_ERROR);
        }
    }


    /**
     * 转发远程控制请求到其他服务器
     */
    private Result<String> forwardRemoteControl(String targetIp, BatterySwapCabinetRemoteControlCmd cmd) {
        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("远程控制失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/main/remoteControl",
                    HttpMethod.POST,
                    new HttpEntity<>(cmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("远程控制失败，无响应内容");
            } else {
                log.error("远程调用失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("远程控制失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("远程调用异常: {}", e.getMessage(), e);
            return ResultHelper.exception("远程控制失败，网络通信异常");
        }
    }



    /**
     * 转发远程控制请求到其他服务器
     */
    private Result<String> forwardBackupRemoteControl(String targetIp, BatterySwapCabinetRemoteControlCmd cmd) {
        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("远程控制失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/backup/remoteControl",
                    HttpMethod.POST,
                    new HttpEntity<>(cmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("远程控制失败，无响应内容");
            } else {
                log.error("远程调用失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("远程控制失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("远程调用异常: {}", e.getMessage(), e);
            return ResultHelper.exception("远程控制失败，网络通信异常");
        }
    }


    /**
     * 转发配置查询请求到其他服务器
     */
    private Result<String> forwardConfigQuery(String targetIp, ConfigQuery cmd) {
        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("配置查询失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/main/configQuery",
                    HttpMethod.POST,
                    new HttpEntity<>(cmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("配置查询失败，无响应内容");
            } else {
                log.error("配置查询失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("配置查询失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("配置查询失败，异常: {}", e.getMessage(), e);
            return ResultHelper.exception("配置查询失败，网络通信异常");
        }
    }

    /**
     * 转发配置查询请求到其他服务器
     */
    private Result<String> forwardBackupConfigQuery(String targetIp, ConfigQuery cmd) {
        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("配置查询失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/backup/configQuery",
                    HttpMethod.POST,
                    new HttpEntity<>(cmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("配置查询失败，无响应内容");
            } else {
                log.error("配置查询失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("配置查询失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("配置查询失败，异常: {}", e.getMessage(), e);
            return ResultHelper.exception("配置查询失败，网络通信异常");
        }
    }

    /**
     * 转发OTA升级请求到其他服务器
     */
    private Result<String> forwardOtaUpgrade(String targetIp, OTAUpgradeCmd cmd) {
        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("配置查询失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/main/otaUpgrade",
                    HttpMethod.POST,
                    new HttpEntity<>(cmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("OTA升级失败，无响应内容");
            } else {
                log.error("OTA升级失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("OTA升级失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("OTA升级失败，异常: {}", e.getMessage(), e);
            return ResultHelper.exception("OTA升级失败，网络通信异常");
        }
    }
    /**
     * 转发OTA升级请求到其他服务器
     */
    private Result<String> forwardBackupOtaUpgrade(String targetIp, OTAUpgradeCmd cmd) {
        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("配置查询失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/backup/otaUpgrade",
                    HttpMethod.POST,
                    new HttpEntity<>(cmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("OTA升级失败，无响应内容");
            } else {
                log.error("OTA升级失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("OTA升级失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("OTA升级失败，异常: {}", e.getMessage(), e);
            return ResultHelper.exception("OTA升级失败，网络通信异常");
        }
    }

    private Result<String> forwardBackupServer(String targetIp, BackupServerCmd cmd) {

        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("备份服务器指令下发失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/backup/backupServer",
                    HttpMethod.POST,
                    new HttpEntity<>(cmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("备份服务器指令下发失败，无响应内容");
            } else {
                log.error("备份服务器指令下发失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("备份服务器指令下发失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("备份服务器指令下发失败，异常: {}", e.getMessage(), e);
            return ResultHelper.exception("备份服务器指令下发失败，网络通信异常");
        }
    }

    /**
     * 创建JSON请求头
     */
    private HttpHeaders createJsonHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }


    private Result<String> forwardBackupAttri(String targetIp, BackupAttriCmd backupAttriCmd) {
        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("远程控制失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/backup/remoteControl",
                    HttpMethod.POST,
                    new HttpEntity<>(backupAttriCmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("远程控制失败，无响应内容");
            } else {
                log.error("远程调用失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("远程控制失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("远程调用异常: {}", e.getMessage(), e);
            return ResultHelper.exception("远程控制失败，网络通信异常");
        }

    }


    private Result<String> forwardBackupSetSystemParam(String targetIp, SetSystemParamCmd setSystemParamCmd) {
        // 从IP映射配置获取目标服务器地址
        String targetServer = ipMappingConfig.getForwardServer(targetIp);

        if (targetServer == null) {
            log.error("找不到IP映射配置: {}", targetIp);
            return ResultHelper.exception("远程控制失败，服务器配置错误");
        }

        try {
            // 执行远程调用并获取结果
            ResponseEntity<Result<String>> response = restTemplate.exchange(
                    targetServer + "/backup/remoteControl",
                    HttpMethod.POST,
                    new HttpEntity<>(setSystemParamCmd, createJsonHeaders()),
                    new ParameterizedTypeReference<Result<String>>() {}
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                Result<String> result = response.getBody();
                return result != null ? result : ResultHelper.exception("远程控制失败，无响应内容");
            } else {
                log.error("远程调用失败，状态码: {}", response.getStatusCode());
                return ResultHelper.exception("远程控制失败，服务器响应异常");
            }
        } catch (RestClientException e) {
            log.error("远程调用异常: {}", e.getMessage(), e);
            return ResultHelper.exception("远程控制失败，网络通信异常");
        }

    }

}

