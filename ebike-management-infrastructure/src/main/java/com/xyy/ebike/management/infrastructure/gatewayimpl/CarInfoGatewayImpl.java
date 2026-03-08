package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.common.utils.*;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.dto.Result;
import com.xyy.ebike.device.paas.api.DeviceInfoApi;
import com.xyy.ebike.device.paas.api.EcuCommandApi;
import com.xyy.ebike.device.paas.api.dto.cmd.DefendCmd;
import com.xyy.ebike.device.paas.api.dto.co.CommandResult;
import com.xyy.ebike.device.paas.api.dto.co.DefendCo;
import com.xyy.ebike.device.paas.api.dto.qry.NoParamQuery;
import com.xyy.ebike.fence.api.ServiceAreaApi;
import com.xyy.ebike.fence.api.dto.packing.FenceCO;
import com.xyy.ebike.fence.api.dto.packing.IdCmd;
import com.xyy.ebike.fence.api.dto.packing.IdsCmd;
import com.xyy.ebike.fence.api.dto.packing.ServiceAreaCO;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.enums.*;
import com.xyy.ebike.management.common.manager.AsyncManager;
import com.xyy.ebike.management.common.utils.DateUtils;
import com.xyy.ebike.management.common.utils.EnumUtil;
import com.xyy.ebike.management.common.utils.IncreaseLongId;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.factory.AsyncFactory;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.infrastructure.convertor.PageConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.*;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.*;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.*;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.*;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.CarInfoProducer;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto.CarBindPartKafkaDto;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto.CarInfoKafkaDto;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto.CarLineStatusKafkaDto;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto.CarOnlineOfflineSuperviseReportDto;
import com.xyy.ebike.rent.api.CarStateApi;
import com.xyy.ebike.rent.api.dto.CarStateCO;
import com.xyy.ebike.rent.api.dto.CarStateCmd;
import com.xyy.ebike.rent.api.dto.OnlineCmd;
import com.xyy.exception.BizException;
import com.xyy.fastid.core.FastId;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.redis.RedisMapper;
import com.xyy.starter.operationlog.annotation.Imei;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import com.xyy.ebike.management.common.enums.*;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.*;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 车辆管理
 *
 * @author wxd
 * @date 2021-10-29 11:41
 */
@Service
@Slf4j
public class CarInfoGatewayImpl extends ServiceImpl<CarInfoMapper, CarInfoDO> implements CarInfoGateway {

    @Resource
    private CarInfoMapper carInfoMapper;

    @Resource
    private CarIncrementIdMapper carIncrementIdMapper;

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private CarBindDeviceRecordMapper carBindDeviceRecordMapper;

    @Resource
    private VoltagePlanMapper voltagePlanMapper;

    @Resource
    private VoltagePlanGateway voltagePlanGateway;

    @Resource
    private CarInfoProducer carInfoProducer;

    @Resource
    private EcuCommandApi ecuCommandApi;

    @Resource
    private FastId fastId;

    @Resource
    private RedissonClient redissonClient;

    @Resource
    private CarStateApi carStateApi;

    @Resource
    private ServiceAreaApi serviceAreaApi;

    @Resource
    private CarInfoGateway carInfoGateway;

    @Autowired
    private DeviceGateway deviceGateway;

    @Autowired
    private PartGateway partGateway;

    @Resource
    private RedisMapper redisMapper;

    @Resource
    private EmployeeTrackGateway employeeTrackGateway;

    @Resource
    private CarPackageGateway carPackageGateway;

    @Resource
    private TenantCarPackageGateway tenantCarPackageGateway;

    @Resource
    private DeviceInfoApi deviceInfoApi;

    @Resource
    private CarTagRecordGateway carTagRecordGateway;

    @Resource
    private UserGateway userGateway;

    @Resource
    private CarBindBatteryRecordMapper carBindBatteryRecordMapper;

    @JProfiler
    @Override
    public Integer add(List<CarInfoEntity> list) {
        list.forEach(this::insert);
        return list.size();
    }

    @JProfiler
    @Override
    public Boolean update(List<CarInfoEntity> list) {
        // 批量更新时有ID
        boolean izHaveId = list.size() > 0 && StringUtils.isNull(list.get(0).getId());
        if (izHaveId) {
            // 导入更新时，没有ID
            List<CarInfoDO> carInfoList = carInfoMapper.selectList(new LambdaQueryWrapper<CarInfoDO>().in(CarInfoDO::getCarId, list.stream().map(CarInfoEntity::getCarId).collect(Collectors.toList())));
            Map<String, CarInfoDO> carMap = carInfoList.stream().collect(Collectors.toMap(CarInfoDO::getCarId, v -> v, (key, value) -> value));
            list.forEach(carInfo -> {
                if (carMap.get(carInfo.getCarId()) != null) {
                    // 车辆编号为空的，不处理
                    carInfo.setId(carMap.get(carInfo.getCarId()).getId()).setImei(carMap.get(carInfo.getCarId()).getImei());
                }
            });
        }
        this.updateBatchById(ConvertorHelper.convert(list, CarInfoDO.class));
        AsyncManager.me().execute(AsyncFactory.updateCarBindVoltagePlan(list, CommandContextHolder.getCommandContext()));
        if (izHaveId) {
            AsyncManager.me().execute(AsyncFactory.carBindPartKafka(list, CommandContextHolder.getCommandContext()));
        }
        return true;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.CAR_INFO_ADD)
    public Integer add(CarInfoEntity carInfoEntity) {
        return insert(carInfoEntity);
    }

    @JProfiler
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OptLog(businessType = OperationTypeEnum.CAR_INFO_BATCH_ADD)
    public Integer batch(int num, CarInfoEntity carInfoEntity) {
        RLock lock = redissonClient.getLock(CommandContextHolder.getCommandContext().getTenantId() + "_insertCarInfo");
        try {
            if (lock.tryLock()) {
                // 获取默认电压方案
                VoltagePlanEntity voltagePlanEntity = voltagePlanGateway.getByType("48V");
                if (voltagePlanEntity == null) {
                    throw new BizException(ManagementMsgCode.DEFAULT_VOLTAGE_PLAN_IS_NULL);
                }
                ArrayList<CarInfoDO> list = new ArrayList<>();
                CarIncrementIdDO carIdDo = carIncrementIdMapper.selectOne(new LambdaQueryWrapper<>());
                long start = carIdDo.getCarId();
                carIdDo.setCarId(carIdDo.getCarId() + num);
                carInfoEntity.setCarId(carIdDo.getCarId().toString());
                // 更新ID表
                carIncrementIdMapper.updateById(carIdDo);
                for (int i = 0; i < num; i++) {
                    CarInfoDO carInfoDO = ConvertorHelper.copyProperties(carInfoEntity, CarInfoDO.class).setCarId((++start) + "").setId(fastId.nextId())
                            .setHelmet("").setRfid("0").setKickstand("0").setCamera("0").setBeacon("0").setDirection("0").setOneClickReturn("0").setNavigation("0").setFaultLight("0").setOverload(0);
                    BaseDO.insertFill(carInfoDO);
                    // 绑定默认电压方案
                    carInfoDO.setVoltagePlanId(voltagePlanEntity.getId());
                    list.add(carInfoDO);
                }
                carInfoMapper.insertBatchSomeColumn(list);
            }
        } finally {
            if (lock.isLocked()) {
                lock.unlock();
            }
        }
        return num;
    }

    @JProfiler
    @Override
    public List<CarResultEntity> batchOnline(Long serviceId, List<CarInfoEntity> list, Double lng, Double lat) {
        List<CarResultEntity> results = new ArrayList<>();
        // 1.服务区校验
        IdCmd idCmd = CommandContextHolder.genParam(IdCmd.class);
        idCmd.setId(serviceId);
        // 服务区不存在时，直接抛出异常
        serviceAreaApi.getServiceAreaById(idCmd);
        list.forEach(entity -> {
            entity.setServiceId(serviceId);
            try {
                CarInfoEntity online = carInfoGateway.online(entity, lng, lat);
                results.add(new CarResultEntity().setSuccess(true).setCarId(entity.getCarId()).setImei(online.getImei()));
            } catch (Throwable e) {
                CarResultEntity carResultEntity = new CarResultEntity().setSuccess(false).setCarId(entity.getCarId());
                if (e instanceof BizException) {
                    carResultEntity.setMsg(((BizException) e).getMsgCode().getMsg());
                } else {
                    carResultEntity.setMsg(e.getMessage());
                }
                results.add(carResultEntity);
                log.error("上架失败：{}", carResultEntity);
            }
        });
        return results;
    }

    @Override
    public List<CarResultEntity> changeServerAndOnline(Long serviceId, List<String> carIds, String nodeUrl) {
        List<CarResultEntity> results = new ArrayList<>();
        // 1.服务区校验
        IdCmd idCmd = CommandContextHolder.genParam(IdCmd.class);
        idCmd.setId(serviceId);
        // 服务区不存在时，直接抛出异常
        serviceAreaApi.getServiceAreaById(idCmd);

        HttpClient client = HttpClient.newHttpClient();
        for (String carId : carIds) {
            CarResultEntity resultEntity = new CarResultEntity().setCarId(carId);
            CarInfoEntity entity = new CarInfoEntity();
            entity.setCarId(carId);
            entity.setServiceId(serviceId);
            try {
                CarInfoEntity onlineMsg = carInfoGateway.online(entity, null, null);
                resultEntity.setSuccess(onlineMsg == null).setMsg(JSONObject.toJSONString(onlineMsg));
                HttpRequest request2 = HttpRequest.newBuilder()
                        .uri(URI.create("http://cfg.xyy.com/ebike/addGrayCarId?tenantId=" + CommandContextHolder.getTenantId() + "&carId=" + carId))
                        .timeout(Duration.ofSeconds(1))
                        .header("content-type", "application/json")
                        .POST(HttpRequest.BodyPublishers.noBody())
                        .build();
                HttpResponse<String> response2 = client.send(request2, HttpResponse.BodyHandlers.ofString());
                String strJson = response2.body();
                log.info("{}加灰结果:{}", carId, strJson);
                JSONObject responseJson = JSON.parseObject(strJson);
                if (Objects.nonNull(responseJson) &&
                        (responseJson.getString("code").equals("0"))) {

                } else {
                    resultEntity.setMsg("加灰失败");
                    log.error("加灰失败：{}", resultEntity);
                }
            } catch (Throwable ex) {
                resultEntity.setSuccess(false);
                if (ex instanceof BizException) {
                    resultEntity.setMsg(((BizException) ex).getMsgCode().getMsg());
                } else {
                    resultEntity.setMsg(ex.getMessage());
                }
                log.error("上架失败：{}", resultEntity);
            }
            results.add(resultEntity);
        }
        return results;
    }

    @Override
    @Transactional
    public Integer bindBatterySn(CarInfoEntity car) {
        if (StringUtils.isEmpty(car.getBatterySn())) {
            // 解绑电池
            CarInfoEntity detail = getCar(car);
            if (StringUtils.isNotEmpty(detail.getBatterySn())) {
                carBindBatteryRecordMapper.insert(new CarBindBatteryRecordDO().setCarId(car.getCarId()).setBatterySn(car.getBatterySn()).setType(0));
            }
        } else {
            // 绑定电池
            carBindBatteryRecordMapper.insert(new CarBindBatteryRecordDO().setCarId(car.getCarId()).setBatterySn(car.getBatterySn()).setType(1));
        }
        int update = carInfoMapper.update(new CarInfoDO(), new LambdaUpdateWrapper<CarInfoDO>().eq(CarInfoDO::getCarId, car.getCarId()).set(CarInfoDO::getBatterySn, car.getBatterySn()));
        updateRedisDetail(car.getCarId());
        return update;
    }

    @Override
    public List<CarInfoEntity> listByCarIds(List<String> carIds) {
        List<CarInfoDO> carInfoDOS = carInfoMapper.selectList(new LambdaQueryWrapper<CarInfoDO>().in(CarInfoDO::getCarId, carIds));
        return ConvertorHelper.convert(carInfoDOS, CarInfoEntity.class);
    }

    @Override
    public List<CarInfoEntity> listByImeis(List<String> imeis) {
        List<CarInfoDO> carInfoDOS = carInfoMapper.selectList(new LambdaQueryWrapper<CarInfoDO>().in(CarInfoDO::getImei, imeis));
        return ConvertorHelper.convert(carInfoDOS, CarInfoEntity.class);
    }

    @JProfiler
    @Override
    public List<CarResultEntity> batchOffline(List<CarInfoEntity> list, Double lng, Double lat) {
        List<CarResultEntity> results = new ArrayList<>();
        list.forEach(entity -> {
            try {
                CarInfoEntity offline = carInfoGateway.offline(entity, lng, lat);
                results.add(new CarResultEntity().setSuccess(true).setCarId(entity.getCarId()).setImei(offline.getImei()));
            } catch (Throwable e) {
                CarResultEntity carResultEntity = new CarResultEntity().setSuccess(false).setCarId(entity.getCarId());
                if (e instanceof BizException) {
                    carResultEntity.setMsg(((BizException) e).getMsgCode().getMsg());
                } else {
                    carResultEntity.setMsg(e.getMessage());
                }
                results.add(carResultEntity);
                log.error("下架失败：{}", carResultEntity);
            }
        });
        return results;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.CAR_BIND_IMEI)
    @Transactional
    public Integer bindImei(CarInfoEntity carInfoEntity) {
        DeviceDO device = deviceMapper.selectOne(new LambdaQueryWrapper<DeviceDO>().eq(DeviceDO::getImei, carInfoEntity.getImei()));
        if (device == null) {
            // 设备不存在
            throw new BizException(ManagementMsgCode.DEVICE_IMEI_ERROR);
        }
        CarInfoDO carInfoByCarId = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getCarId, carInfoEntity.getCarId()));
        CarInfoDO carInfoByImei = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getImei, carInfoEntity.getImei()));
        if (carInfoByImei != null) {
            if (carInfoEntity.getCarId().equals(carInfoByImei.getCarId())) {
                return null;
            }
            // 该中控已和车辆 carInfo.getId() 绑定
            throw new BizException(ManagementMsgCode.DEVICE_HAS_BIND_CAR, "该设备已和\"" + carInfoByImei.getCarId() + "\"绑定，请先解绑");
        }
        if (carInfoByCarId == null) {
            // 车辆不存在
            throw new BizException(ManagementMsgCode.CAR_ID_ERROR);
        }
        if (carInfoByCarId.getImei() != null) {
            if (carInfoByCarId.getImei().equals(carInfoEntity.getImei())) {
                return null;
            }
            // 该车辆已和设备 carInfo.getImei() 绑定
            throw new BizException(ManagementMsgCode.CAR_HAS_BIND_DEVICE, "该设备已和\"" + carInfoByCarId.getImei() + "\"绑定，请先解绑");
        }
        // 绑定设备
        LambdaQueryWrapper<CarInfoDO> wrapper = new LambdaQueryWrapper<>();
        CarInfoDO carInfoDO = ConvertorHelper.copyProperties(carInfoEntity, CarInfoDO.class);
        carInfoDO.setHelmet(null);
        carInfoDO.setBindTime(LocalDateTime.now());
        carInfoDO.setImeiMac(carInfoEntity.getImei().substring(3));
        wrapper.eq(CarInfoDO::getCarId, carInfoDO.getCarId());
        if (StringUtils.isNotEmpty(carInfoByCarId.getHelmet()) && !"1".equals(carInfoEntity.getHelmet())) {
            //如果车辆还未绑定中控时已被头盔绑定 则将中控与头盔在硬件层面再绑定一次
            deviceGateway.deviceBindHelmet(carInfoEntity.getImei(), carInfoByCarId.getHelmet());
        }
        // 记录员工操作日志
        addEmployeeOperation(carInfoEntity.getCarId(), carInfoEntity.getLng(), carInfoEntity.getLat(), EmployeeOperationTypeEnum.CAR_BINDING.getType());
        // 记录绑定日志
        if (carInfoMapper.update(carInfoDO, wrapper) > 0) {
            updateRedisDetail(new String[]{carInfoDO.getCarId()});
            carBindDeviceRecordMapper.insert(ConvertorHelper.copyProperties(carInfoEntity, CarBindDeviceRecordDO.class));
            // 维护绑定关系
            carInfoProducer.carBindStatus(
                    ConvertorHelper.copyProperties(carInfoEntity, CarInfoKafkaDto.class)
                            .setTenantId(CommandContextHolder.getCommandContext().getTenantId())
                            .setType(CarBindTypeEnum.BIND.getCode()).setTraceId(CommandContextHolder.getCommandContext().getTraceId()));
        }
        return 1;
    }

    @JProfiler
    @Override
    public CarInfoEntity getBind(CarInfoEntity carInfoEntity) {
        if (StringUtils.isNotEmpty(carInfoEntity.getCarId())) {
            CarInfoDO carInfoDO = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getCarId, carInfoEntity.getCarId()));
            if (carInfoDO == null) {
                return null;
            }
            return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
        } else if (StringUtils.isNotEmpty(carInfoEntity.getImei())) {
            CarInfoDO carInfoDO = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getImei, carInfoEntity.getImei()));
            if (carInfoDO == null) {
                return null;
            }
            return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
        } else if (StringUtils.isNotEmpty(carInfoEntity.getHelmet())) {
            CarInfoDO carInfoDO = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getHelmet, carInfoEntity.getHelmet()));
            if (carInfoDO == null) {
                return null;
            }
            return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
        } else {
            throw new BizException(ManagementMsgCode.PARAM_MISS);
        }
    }

    @Transactional
    @JProfiler
    @Override
    public Boolean bindHelmet(CarInfoEntity carInfoEntity) {
//        PartEntity helmet = partGateway.getByHelmet(carInfoEntity.getHelmet());
//        if (helmet == null) {
//            //头盔不存在
//            throw new BizException(ManagementMsgCode.HELMET_MAC_ERROR);
//        }
        CarInfoDO carInfoByCarId = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getCarId, carInfoEntity.getCarId()));
        if (StringUtils.isNull(carInfoByCarId)) {
            // 车辆不存在
            throw new BizException(ManagementMsgCode.CAR_ID_ERROR);
        }
        if (!StringUtils.isEmpty(carInfoByCarId.getHelmet())) {
            //该车辆已被头盔 carInfoByCarId.getHelmet() 绑定
            if (carInfoEntity.getHelmet().equals(carInfoByCarId.getHelmet())) {
                return null;
            }
            throw new BizException(ManagementMsgCode.CAR_HAS_BIND_HELMET, "车辆已被绑定头盔，编号：" + carInfoByCarId.getHelmet());
        }
        if (!"1".equals(carInfoEntity.getHelmet())) {
            CarInfoDO carInfoByHelmet = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getHelmet, carInfoEntity.getHelmet()));
            if (carInfoByHelmet != null) {
                //该头盔已被车辆 carInfoByHelmet.getCarId() 绑定
                throw new BizException(ManagementMsgCode.HELMET_HAS_BIND_CAR, carInfoByHelmet.getCarId());
            }
            if (StringUtils.isNotEmpty(carInfoByCarId.getImei())) {
                //硬件层面绑定
                deviceGateway.deviceBindHelmet(carInfoByCarId.getImei(), carInfoEntity.getHelmet());
            }
            partGateway.insert(carInfoEntity.getHelmet());
        }
        //数据库层面绑定
        carInfoByCarId.setHelmet(carInfoEntity.getHelmet());
        carInfoMapper.updateById(carInfoByCarId);
        carBindPartKafka(carInfoEntity.getCarId(), carInfoEntity.getImei(), 1);
        return updateRedisDetail(new String[]{carInfoByCarId.getCarId()});
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.CAR_BIND_VOLTAGE)
    public Integer bindVoltagePlan(Long voltagePlanId, String[] carIds) {
        // 电压方案是否存在
        if (voltagePlanMapper.selectCount(new LambdaQueryWrapper<VoltagePlanDO>().eq(VoltagePlanDO::getId, voltagePlanId)) == 0) {
            throw new BizException(ManagementMsgCode.VOLTAGE_PLAN_ID_ERROR);
        }
        // 绑定数据
        LambdaUpdateWrapper<CarInfoDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(CarInfoDO::getVoltagePlanId, voltagePlanId).in(CarInfoDO::getCarId, carIds);
        int count = carInfoMapper.update(new CarInfoDO(), wrapper);
        if (count > 0) {
            updateRedisDetail(carIds);
        }
        return count;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.CAR_INFO_PAGE)
    public PageDTO<CarInfoEntity> page(PageQuery pageQuery) {
        Wrapper<CarInfoDO> wrapper = getWrapper(ConvertorHelper.copyProperties(pageQuery, CarInfoEntity.class));
        Page<CarInfoDO> pages = carInfoMapper.selectPage(new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize()), wrapper);
        return PageConvertorHelper.convert(pages, CarInfoEntity.class);
    }

    @JProfiler
    @Override
    public List<CarInfoEntity> list(CarInfoEntity carInfoEntity) {
        Wrapper<CarInfoDO> wrapper = getWrapper(ConvertorHelper.copyProperties(carInfoEntity, CarInfoEntity.class));
        return ConvertorHelper.convert(carInfoMapper.selectList(wrapper), CarInfoEntity.class);
    }


    @JProfiler
    @Override
    public List<CarInfoEntity> exportList(CarInfoEntity carInfoEntity) {
        Wrapper<CarInfoDO> wrapper = getWrapper(ConvertorHelper.copyProperties(carInfoEntity, CarInfoEntity.class));
        List<CarInfoEntity> list = ConvertorHelper.convert(carInfoMapper.selectList(wrapper), CarInfoEntity.class);
        // 获取serviceName
        List<Long> serviceIds = list.stream().map(CarInfoEntity::getServiceId).distinct().collect(Collectors.toList());
        serviceIds.remove(null);
        if (StringUtils.isNotEmpty(serviceIds)) {
            IdsCmd idsCmd = CommandContextHolder.genParam(IdsCmd.class);
            log.info("carInfo serviceIds:{}", serviceIds);
            idsCmd.setIds(serviceIds);
            List<ServiceAreaCO> serviceList = null;
            try {
                serviceList = ResultHelper.getResultData(serviceAreaApi.getServiceAreaByIds(idsCmd));
            } catch (Throwable e) {
                log.error("carInfo feign call serviceAreaApi#getServiceAreaByIds error:{}", e);
            }
            Map<Long, List<ServiceAreaCO>> serviceAreaCoMap = serviceList.stream().collect(Collectors.groupingBy(FenceCO::getId));
            // id 映射到 name
            list.forEach(c -> {
                c.setServiceName(Optional.ofNullable(serviceAreaCoMap.get(c.getServiceId())).map(s -> s.get(0)).map(FenceCO::getName).orElse("未上架"));
            });
        }
        // 获取电压方案名字
        List<Long> voltageIds = list.stream().map(CarInfoEntity::getVoltagePlanId).distinct().collect(Collectors.toList());
        voltageIds.remove(null);
        if (StringUtils.isNotEmpty(voltageIds)) {
            List<VoltagePlanEntity> entityList = voltagePlanGateway.getByIds(voltageIds);
            Map<Long, List<VoltagePlanEntity>> VoltagePlanEntityMap = entityList.stream().collect(Collectors.groupingBy(VoltagePlanEntity::getId));
            // id 映射到 name
            list.forEach(c -> {
                c.setVoltagePlanName(Optional.ofNullable(VoltagePlanEntityMap.get(c.getVoltagePlanId())).map(s -> s.get(0)).map(VoltagePlanEntity::getName).orElse("48V默认"));
            });
        }
        return list;
    }

    @Override
    public CarInfoEntity getByImei(@Imei String imei) {
        CarInfoDO carInfoDO = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getImei, imei)
                .select(CarInfoDO::getCarId, CarInfoDO::getVoltagePlanId, CarInfoDO::getBatterySn));
        return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.CAR_UNBIND_IMEI)
    @Transactional
    public Integer unbindImei(CarInfoEntity carInfoEntity) {
        // 车辆和设备是否匹配
        if (carInfoMapper.selectCount(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getCarId, carInfoEntity.getCarId()).eq(CarInfoDO::getImei, carInfoEntity.getImei())) == 0) {
            throw new BizException(ManagementMsgCode.CAR_BIND_IMEI_ERROR);
        }
        // 校验车辆状态
        try {
            CarStateCO carState = ResultHelper.getResultData(carStateApi.getCarState(CommandContextHolder.genParam(CarStateCmd.class, carInfoEntity)));
            Integer rideState = carState.getRideState();
            if (CarStateEnum.CAR_STATE_RIDING.getCode().equals(rideState) || CarStateEnum.CAR_STATE_HAS_SUBSCRIBE.getCode().equals(rideState)) {
                log.error("车辆{}-{}", carInfoEntity.getCarId(), EnumUtil.getByCode(CarStateEnum.class, rideState));
                throw new BizException(ManagementMsgCode.CAR_STATE_ERROR);
            }
            List<Integer> opeStateList = carState.getOpeState();
            if (opeStateList == null || !opeStateList.contains(1)) {
                log.error("车辆：{}非下架状态，无法解绑", carInfoEntity.getCarId());
                throw new BizException(ManagementMsgCode.CAR_HAS_ONLINE);
            }
        } catch (BizException e) {
            throw e;
        } catch (Throwable e) {
            log.error("车辆{}状态查询异常", carInfoEntity.getCarId(), e);
            throw e;
        }
        // 解绑设备
        LambdaUpdateWrapper<CarInfoDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(CarInfoDO::getImei, null).set(CarInfoDO::getImeiMac, null).set(CarInfoDO::getBindTime, null).set(CarInfoDO::getServiceId, null)
                .eq(CarInfoDO::getCarId, carInfoEntity.getCarId());
        // 记录员工操作日志
        addEmployeeOperation(carInfoEntity.getCarId(), carInfoEntity.getLng(), carInfoEntity.getLat(), EmployeeOperationTypeEnum.CAR_UNBINDING.getType());

        // 删除解绑日志
        if (carInfoMapper.update(new CarInfoDO(), wrapper) > 0) {
            // 更新缓存
            updateRedisDetail(new String[]{carInfoEntity.getCarId()});
            redisMapper.delete(ManagementRedisKey.CAR_DETAILS_BY_IMEI.format(CommandContextHolder.getCommandContext().getTenantId(), carInfoEntity.getImei()));
            carBindDeviceRecordMapper.delete(
                    new LambdaQueryWrapper<CarBindDeviceRecordDO>()
                            .eq(CarBindDeviceRecordDO::getCarId, carInfoEntity.getCarId())
                            .eq(CarBindDeviceRecordDO::getImei, carInfoEntity.getImei()));
            // 发送解绑消息
            carInfoProducer.carBindStatus(
                    ConvertorHelper.copyProperties(carInfoEntity, CarInfoKafkaDto.class)
                            .setTenantId(CommandContextHolder.getCommandContext().getTenantId())
                            .setType(CarBindTypeEnum.UN_BIND.getCode()).setTraceId(CommandContextHolder.getCommandContext().getTraceId()));

        }
        return 1;
    }

    @JProfiler
    @Override
    public Boolean unbindHelmet(CarInfoEntity carInfoEntity) {
        CarInfoDO carInfoByCarId = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getCarId, carInfoEntity.getCarId()));
        if (carInfoByCarId == null) {
            // 车辆不存在
            throw new BizException(ManagementMsgCode.CAR_ID_ERROR);
        }
        if (!carInfoByCarId.getHelmet().equals(carInfoEntity.getHelmet())) {
            throw new BizException(ManagementMsgCode.CAR_MIS_MATCH_HElMET);
        }
        if (!"1".equals(carInfoEntity.getHelmet())) {
            PartEntity helmet = partGateway.getByHelmet(carInfoEntity.getHelmet());
            if (helmet == null) {
                //头盔不存在
                throw new BizException(ManagementMsgCode.HELMET_MAC_ERROR);
            }
            if (StringUtils.isNotEmpty(carInfoByCarId.getImei())) {
                deviceGateway.deviceUnbindHelmet(carInfoByCarId.getImei(), carInfoEntity.getHelmet());
            }
        }
        carInfoByCarId.setHelmet("");
        carInfoMapper.updateById(carInfoByCarId);
        carBindPartKafka(carInfoEntity.getCarId(), carInfoEntity.getImei(), 0);
        return updateRedisDetail(new String[]{carInfoEntity.getCarId()});
    }

    @Override
    public CarInfoEntity getCar(CarInfoEntity carInfoEntity) {
        boolean getCarByCarId = StringUtils.isNotNull(carInfoEntity.getCarId()) && StringUtils.isNull(carInfoEntity.getId()) && StringUtils.isEmpty(carInfoEntity.getImei());
        boolean getCarByImei = StringUtils.isNull(carInfoEntity.getCarId()) && StringUtils.isNull(carInfoEntity.getId()) && StringUtils.isNotEmpty(carInfoEntity.getImei());
        if (getCarByCarId) {
            return detailByCarId(carInfoEntity.getCarId());
        }
        if (getCarByImei) {
            return detailByImei(carInfoEntity.getImei());
        }
        LambdaQueryWrapper<CarInfoDO> wrapper = new LambdaQueryWrapper<CarInfoDO>()
                .eq(StringUtils.isNotNull(carInfoEntity.getId()), CarInfoDO::getId, carInfoEntity.getId())
                .eq(StringUtils.isNotNull(carInfoEntity.getCarId()), CarInfoDO::getCarId, carInfoEntity.getCarId())
                .eq(StringUtils.isNotEmpty(carInfoEntity.getImei()), CarInfoDO::getImei, carInfoEntity.getImei());
        CarInfoDO carInfoDO = carInfoMapper.selectOne(wrapper);
        if (StringUtils.isNull(carInfoDO)) {
            throw new BizException(ManagementMsgCode.CAR_ID_ERROR);
        }
        return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
    }

    @JProfiler
    @Override
    public CarInfoEntity getCarByBatterySn(String batterySn) {
        LambdaQueryWrapper<CarInfoDO> wrapper = new LambdaQueryWrapper<CarInfoDO>()
                .eq(CarInfoDO::getBatterySn, batterySn);
        CarInfoDO carInfoDO = carInfoMapper.selectOne(wrapper);
        return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
    }

    private CarInfoEntity detailByCarId(String carId) {
        String key = ManagementRedisKey.CAR_DETAILS_BY_CARID.format(CommandContextHolder.getCommandContext().getTenantId(), carId);
        String carDetails = redisMapper.get(key);
        try {
            if (carDetails != null) {
                return JsonUtils.fromJson(carDetails, CarInfoEntity.class);
            }
        } catch (Exception e) {
            log.warn("get car details from redis by carid and convert to CarInfoEntity fail", e);
        }
        CarInfoDO carInfoDO = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>()
                .eq(CarInfoDO::getCarId, carId));
        if (carInfoDO == null) {
            throw new BizException(ManagementMsgCode.CAR_ID_ERROR);
        }
        redisMapper.set(key, JsonUtils.toJson(carInfoDO));
        return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
    }

    @Override
    @JProfiler
    public List<String> getImeiByCarIdList(List<String> carIds) {
        List<CarInfoDO> carInfoDOS = carInfoMapper.selectList(new LambdaQueryWrapper<CarInfoDO>().select(CarInfoDO::getImei).in(CarInfoDO::getCarId, carIds));
        return carInfoDOS.stream().map(CarInfoDO::getImei).collect(Collectors.toList());
    }

    @JProfiler
    @Override
    public List<CarInfoEntity> checkCarListInServiceId(List<String> carIds, Long serviceId) {
        List<CarInfoDO> carInfoDOS = carInfoMapper.selectList(new LambdaQueryWrapper<CarInfoDO>()
                .select(CarInfoDO::getCarId, CarInfoDO::getImei)
                .eq(CarInfoDO::getServiceId, serviceId)
                .in(CarInfoDO::getCarId, carIds));
        return ConvertorHelper.convert(carInfoDOS, CarInfoEntity.class);
    }

    private CarInfoEntity detailByImei(String imei) {
        String key = ManagementRedisKey.CAR_DETAILS_BY_IMEI.format(CommandContextHolder.getCommandContext().getTenantId(), imei);
        String carDetails = redisMapper.get(key);
        try {
            if (carDetails != null) {
                return JsonUtils.fromJson(carDetails, CarInfoEntity.class);
            }
        } catch (Exception e) {
            log.warn("get car details from redis by imei and convert to CarInfoEntity fail", e);
        }
        CarInfoDO carInfoDO = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>()
                .eq(CarInfoDO::getImei, imei));
        if (carInfoDO == null) {
            throw new BizException(ManagementMsgCode.CAR_ID_ERROR);
        }
        redisMapper.set(key, JsonUtils.toJson(carInfoDO));
        return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
    }

    @Override
    public boolean updateRedisDetail(String... carIds) {
        LambdaQueryWrapper<CarInfoDO> wrapper = new LambdaQueryWrapper<CarInfoDO>().in(CarInfoDO::getCarId, carIds);
        List<CarInfoDO> carList = carInfoMapper.selectList(wrapper);
        carList.forEach(carInfo -> {
            String carIdKey = ManagementRedisKey.CAR_DETAILS_BY_CARID.format(CommandContextHolder.getCommandContext().getTenantId(), carInfo.getCarId());
            String imeiKey = ManagementRedisKey.CAR_DETAILS_BY_IMEI.format(CommandContextHolder.getCommandContext().getTenantId(), carInfo.getImei());
            redisMapper.set(carIdKey, JsonUtils.toJson(carInfo), 1, TimeUnit.DAYS);
            if (StringUtils.isNotEmpty(carInfo.getImei())) {
                redisMapper.set(imeiKey, JsonUtils.toJson(carInfo), 1, TimeUnit.DAYS);
            }
        });
        return true;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.CAR_ONLINE)
    public CarInfoEntity online(CarInfoEntity entity, Double lng, Double lat) {
        // 2.车辆状态校验(骑行中和用户预约，无法上架)
        // 3.车辆已在其他服务区上架
        // 4.写入serviceId 到car_info表
        // 5.修改车辆状态为上架状态
        // 6.围栏使能
        // 7.清除异常工单
        // 8.设防
        // 9.上报还车信息
        // ----
        Assert.notNull(entity.getServiceId(), ManagementMsgCode.SERVICE_NOT_EXIST);
        CarInfoDO carInfoDO = getOnlineCheck(entity);
        // 发送命令 调用设备发送命令远程服务
        DefendCmd defendCmd = CommandContextHolder.genParam(DefendCmd.class);
        defendCmd.setDefend(DeviceDefendTypeEnum.DEFEND.getCode());
        defendCmd.setImei(carInfoDO.getImei());
        defendCmd.setCarId(carInfoDO.getCarId());
        defendCmd.setAsync(true);
        try {
            Result<CommandResult<DefendCo>> ecuResult = ecuCommandApi.defendCommand(defendCmd);
            if (!ecuResult.isSuccess()) {
                log.error("{}-{}-失败:{}", carInfoDO.getCarId(), DeviceDefendTypeEnum.DEFEND.getMsg(), ecuResult.getMsg());
            }
        } catch (Throwable e) {
            log.error("{}-{}-失败:{}", carInfoDO.getCarId(), DeviceDefendTypeEnum.DEFEND.getMsg(), e);
            throw e;
        }
        // 发送车辆上架的消息
        carInfoProducer.carLineStatus(
                new CarLineStatusKafkaDto()
                        .setCarId(carInfoDO.getCarId())
                        .setServiceId(entity.getServiceId())
                        .setImei(carInfoDO.getImei())
                        .setType(CarLineTypeEnum.ON_LINE.getCode())
                        .setTenantId(CommandContextHolder.getTenantId())
                        .setTraceId(CommandContextHolder.getCommandContext().getTraceId())
        );
        LambdaUpdateWrapper<CarInfoDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(CarInfoDO::getServiceId, entity.getServiceId()).eq(CarInfoDO::getCarId, carInfoDO.getCarId());
        carInfoMapper.update(new CarInfoDO(), wrapper);
        // 删除缓存
        updateRedisDetail(new String[]{carInfoDO.getCarId()});
        // 上报车辆上架状态
        // 调用上架远程服务
        OnlineCmd onlineCmd = CommandContextHolder.genParam(OnlineCmd.class);
        onlineCmd.setCarIds(Arrays.asList(new String[]{entity.getCarId()}));
        ResultHelper.getResultData(carStateApi.carOnline(onlineCmd));
        // 员工轨迹-车辆上架日志
        addEmployeeOperation(carInfoDO.getCarId(), lng, lat, EmployeeOperationTypeEnum.ON_LINE.getType());
        // 清除 车辆标签 （服务区变更）
        if (!Objects.equals(carInfoDO.getOldServiceId(), entity.getServiceId())) {
            carTagRecordGateway.carTagRecordDel(entity.getCarId());
        }
        // 监管上报车辆上架事件
        carInfoProducer.carOnlineOfflineSuperviseReport(
                CommandContextHolder.genParam(CarOnlineOfflineSuperviseReportDto.class)
                        .setImei(carInfoDO.getImei())
                        .setVehicleCode(carInfoDO.getCarId())
                        .setVehiclePlate(carInfoDO.getCarNo())
                        .setServiceId(entity.getServiceId())
                        .setReportType(ReportTypeEnum.OnCmd.getReportType())
        );
        log.info("租户（{}）车辆（{}）上架成功", CommandContextHolder.getCommandContext().getTenantId(), carInfoDO.getCarId());
        return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
    }

    private CarInfoDO getOnlineCheck(CarInfoEntity entity) {
        // 1.车辆绑定设备
        CarInfoDO carInfoDO = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getCarId, entity.getCarId()));
        Assert.notNull(carInfoDO, ManagementMsgCode.CAR_ID_ERROR);
        Assert.notNull(carInfoDO.getImei(), ManagementMsgCode.CAR_NOT_BIND_IMEI);
//        Assert.notNull(carInfoDO.getVoltagePlanId(), ManagementMsgCode.CAR_NOT_BIND_VOLTAGE);
        // 2.车辆状态判断
        try {
            CarStateCO carState = ResultHelper.getResultData(carStateApi.getCarState(CommandContextHolder.genParam(CarStateCmd.class, entity)));
            Integer rideState = carState.getRideState();
            List<Integer> opeStateList = carState.getOpeState();
            if (CarStateEnum.CAR_STATE_RIDING.getCode().equals(rideState) || CarStateEnum.CAR_STATE_HAS_SUBSCRIBE.getCode().equals(rideState) || CarStateEnum.CAR_TEMP_PARKING.getCode().equals(rideState)) {
                log.error("车辆{}-{}", carInfoDO.getCarId(), EnumUtil.getByCode(CarStateEnum.class, rideState));
                throw new BizException(ManagementMsgCode.CAR_STATE_ERROR);
            }
            if (opeStateList == null || !opeStateList.contains(1)) {
                throw new BizException(ManagementMsgCode.CAR_HAS_ONLINE);
            }
        } catch (BizException e) {
            throw e;
        } catch (Throwable e) {
            log.error("车辆{}状态查询异常", carInfoDO.getCarId(), e);
            throw e;
        }
        // 获取套餐数
        String tenantId = CommandContextHolder.getTenantId();
        TenantCarPackageEntity carPackageEntity = tenantCarPackageGateway.details(tenantId);
        if (carPackageEntity != null) {
            Long packageId = carPackageEntity.getCarPackageId();
            // 获取当前租户下的上架总车辆数 上架车辆不可超过套参数
            NoParamQuery qry = CommandContextHolder.genParam(NoParamQuery.class);
            int count = ResultHelper.getResultData(deviceInfoApi.onlineNumByTenantId(qry));
            int carPackageNum = carPackageGateway.getById(packageId).getCarNumber();
            if (count >= carPackageNum) {
                throw new BizException(ManagementMsgCode.BEYOND_THE_PACKAGE);
            }
        }
        return carInfoDO;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.CAR_OFFLINE)
    public CarInfoEntity offline(CarInfoEntity entity, Double lng, Double lat) {
        CarInfoDO carInfoDO = getOfflineCheck(entity);
        // 发送命令 调用设备发送命令远程服务
        DefendCmd defendCmd = CommandContextHolder.genParam(DefendCmd.class);
        defendCmd.setDefend(DeviceDefendTypeEnum.UN_DEFEND.getCode());
        defendCmd.setImei(carInfoDO.getImei());
        defendCmd.setCarId(carInfoDO.getCarId());
        defendCmd.setAsync(true);
        try {
            Result<CommandResult<DefendCo>> ecuResult = ecuCommandApi.defendCommand(defendCmd);
            if (!ecuResult.isSuccess()) {
                log.error("{}-{}-失败:{}", carInfoDO.getCarId(), DeviceDefendTypeEnum.UN_DEFEND.getMsg(), ecuResult.getMsg());
            }
        } catch (Throwable e) {
            log.error("{}-{}-失败:{}", carInfoDO.getCarId(), DeviceDefendTypeEnum.UN_DEFEND.getMsg(), e);
        }
        // 发送车辆下架的消息
        carInfoProducer.carLineStatus(
                new CarLineStatusKafkaDto()
                        .setCarId(carInfoDO.getCarId())
                        .setServiceId(carInfoDO.getServiceId())
                        .setImei(carInfoDO.getImei())
                        .setType(CarLineTypeEnum.OFF_LINE.getCode())
                        .setTenantId(CommandContextHolder.getTenantId())
                        .setTraceId(CommandContextHolder.getCommandContext().getTraceId())
        );
        // 调用下架远程服务
        OnlineCmd onlineCmd = CommandContextHolder.genParam(OnlineCmd.class);
        onlineCmd.setCarIds(Arrays.asList(new String[]{entity.getCarId()}));
        ResultHelper.getResultData(carStateApi.carOffline(onlineCmd));
        // 解绑服务区
        carInfoMapper.update(new CarInfoDO(), new UpdateWrapper<CarInfoDO>().set(true, "service_id", null)
                .set(true, "old_service_id", carInfoDO.getServiceId()).eq("id", carInfoDO.getId()));
        // 删除缓存
        updateRedisDetail(new String[]{carInfoDO.getCarId()});
        // 记录员工操作记录
        addEmployeeOperation(entity.getCarId(), lng, lat, EmployeeOperationTypeEnum.OFF_LINE.getType());
        // 监管上报车辆上架事件
        carInfoProducer.carOnlineOfflineSuperviseReport(
                CommandContextHolder.genParam(CarOnlineOfflineSuperviseReportDto.class)
                        .setImei(carInfoDO.getImei())
                        .setVehicleCode(carInfoDO.getCarId())
                        .setVehiclePlate(carInfoDO.getCarNo())
                        .setServiceId(carInfoDO.getServiceId())
                        .setReportType(ReportTypeEnum.DownCmd.getReportType())
        );
        log.info("租户（{}）车辆（{}）下架成功", CommandContextHolder.getCommandContext().getTenantId(), carInfoDO.getCarId());
        return ConvertorHelper.copyProperties(carInfoDO, CarInfoEntity.class);
    }

    private CarInfoDO getOfflineCheck(CarInfoEntity entity) {
        CarInfoDO carInfoDO = carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getCarId, entity.getCarId()));
        Assert.notNull(carInfoDO, ManagementMsgCode.CAR_ID_ERROR);
        Assert.notNull(carInfoDO.getImei(), ManagementMsgCode.CAR_NOT_BIND_IMEI);
//        Assert.notNull(carInfoDO.getVoltagePlanId(), ManagementMsgCode.CAR_NOT_BIND_VOLTAGE);
        Assert.notNull(carInfoDO.getServiceId(), ManagementMsgCode.CAR_NOT_BIND_SERVICE);
        // 判断操作人，是否有车辆所在服务区权限
        Boolean izServicePermission = userGateway.izServicePermission(CommandContextHolder.getPin(), carInfoDO.getServiceId());
        if (!izServicePermission) {
            throw new BizException(ManagementMsgCode.NO_SERVICE_PERMISSION);
        }
        // 2.车辆状态判断
        try {
            CarStateCO carState = ResultHelper.getResultData(carStateApi.getCarState(CommandContextHolder.genParam(CarStateCmd.class, entity)));
            Integer rideState = carState.getRideState();
            if (CarStateEnum.CAR_STATE_RIDING.getCode().equals(rideState) || CarStateEnum.CAR_STATE_HAS_SUBSCRIBE.getCode().equals(rideState) || CarStateEnum.CAR_TEMP_PARKING.getCode().equals(rideState)) {
                log.error("车辆{}-{}", carInfoDO.getCarId(), EnumUtil.getByCode(CarStateEnum.class, rideState));
                throw new BizException(ManagementMsgCode.CAR_STATE_ERROR);
            }
            List<Integer> opeStateList = carState.getOpeState();
            if (opeStateList != null && opeStateList.contains(1)) {
                throw new BizException(ManagementMsgCode.CAR_HAS_OFFLINE);
            }
        } catch (BizException e) {
            throw e;
        } catch (Throwable e) {
            log.error("车辆{}状态查询异常", carInfoDO.getCarId(), e);
            throw e;
        }
        return carInfoDO;
    }

    @Override
    public List<CarOperationNumEntity> getOnlineCarNum() {
        return carInfoMapper.getOnlineCarNum();
    }

    @Override
    public boolean isExportExist(String key, long timeout) {
        return redisMapper.setNX(key, "1", timeout, TimeUnit.SECONDS);
    }

    @Override
    public void delExportKey(String key) {
        redisMapper.delete(key);
    }

    @Override
    public CarInfoEntity onlineCheck(String carId) {
        return ConvertorHelper.copyProperties(getOnlineCheck(new CarInfoEntity().setCarId(carId)), CarInfoEntity.class);
    }

    @Override
    public CarInfoEntity offlineCheck(String carId) {
        CarInfoEntity carInfoEntity = ConvertorHelper.copyProperties(getOfflineCheck(new CarInfoEntity().setCarId(carId)), CarInfoEntity.class);
        // 获取服务区名称
        IdCmd idCmd = CommandContextHolder.genParam(IdCmd.class);
        idCmd.setId(carInfoEntity.getServiceId());
        try {
            ServiceAreaCO serviceAreaCO = ResultHelper.getResultData(serviceAreaApi.getServiceAreaById(idCmd));
            if (serviceAreaCO != null) {
                carInfoEntity.setServiceName(serviceAreaCO.getName());
            }
        } catch (Exception e) {
            if (e instanceof BizException) {
                BizException biz = (BizException) e;
                log.warn("get service name error,code = {},msg = {}", biz.getMsgCode(), biz.getMessage());
            } else {
                log.warn("get service name error", e);
            }
            carInfoEntity.setServiceName("获取服务区名称失败");
        }
        return carInfoEntity;
    }

    @Override
    public CarInfoEntity getCarById(String carId) {
        return detailByCarId(carId);
    }

    @Override
    public Boolean createRadPacketCar(CarInfoEntity entity) {
        CarInfoDO carInfoDO = ConvertorHelper.copyProperties(detailByImei(entity.getImei()), CarInfoDO.class);
        if (Objects.isNull(carInfoDO)) {
            log.info("red packet car get by imei is null,imei:{}", entity.getImei());
            return true;
        }
        if (carInfoDO.getExpirationTime() == null || carInfoDO.getExpirationTime().isBefore(LocalDateTime.now())) {
            carInfoDO.setExpirationTime(entity.getExpirationTime())
                    .setActivityId(entity.getActivityId())
                    .setRewardMoney(entity.getRewardMoney());
            carInfoMapper.updateById(carInfoDO);
            updateRedisDetail(new String[]{carInfoDO.getCarId()});
        }
        return true;
    }

    @Override
    public Boolean updateExpirationTime(String carId, LocalDateTime expirationTime) {
        carInfoMapper.update(null, new LambdaUpdateWrapper<CarInfoDO>().eq(CarInfoDO::getCarId, carId).set(CarInfoDO::getExpirationTime, expirationTime));
        updateRedisDetail(new String[]{carId});
        return true;
    }

    private Wrapper<CarInfoDO> getWrapper(CarInfoEntity carInfoEntity) {
        LambdaQueryWrapper<CarInfoDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotNull(carInfoEntity.getCarId()), CarInfoDO::getCarId, carInfoEntity.getCarId())
                .eq(StringUtils.isNotNull(carInfoEntity.getImei()), CarInfoDO::getImei, carInfoEntity.getImei())
                .eq(StringUtils.isNotNull(carInfoEntity.getCarNo()), CarInfoDO::getCarNo, carInfoEntity.getCarNo())
                .eq(StringUtils.isNotNull(carInfoEntity.getBrand()), CarInfoDO::getBrand, carInfoEntity.getBrand())
                .eq(StringUtils.isNotNull(carInfoEntity.getModel()), CarInfoDO::getModel, carInfoEntity.getModel())
                .eq(StringUtils.isNotNull(carInfoEntity.getArea()), CarInfoDO::getArea, carInfoEntity.getArea())
                .eq(StringUtils.isNotNull(carInfoEntity.getVoltagePlanId()), CarInfoDO::getVoltagePlanId, carInfoEntity.getVoltagePlanId())
                .like(StringUtils.isNotEmpty(carInfoEntity.getHelmet()), CarInfoDO::getHelmet, carInfoEntity.getHelmet())
                .eq(StringUtils.isNotEmpty(carInfoEntity.getCamera()), CarInfoDO::getCamera, carInfoEntity.getCamera())
                .eq(StringUtils.isNotEmpty(carInfoEntity.getBeacon()), CarInfoDO::getBeacon, carInfoEntity.getBeacon())
                .eq(StringUtils.isNotEmpty(carInfoEntity.getDirection()), CarInfoDO::getDirection, carInfoEntity.getDirection())
                .eq(StringUtils.isNotEmpty(carInfoEntity.getRfid()), CarInfoDO::getRfid, carInfoEntity.getRfid())
                .eq(StringUtils.isNotEmpty(carInfoEntity.getKickstand()), CarInfoDO::getKickstand, carInfoEntity.getKickstand())
                .eq(StringUtils.isNotEmpty(carInfoEntity.getOneClickReturn()), CarInfoDO::getOneClickReturn, carInfoEntity.getOneClickReturn())
                .eq(StringUtils.isNotEmpty(carInfoEntity.getFaultLight()), CarInfoDO::getFaultLight, carInfoEntity.getFaultLight())
                .eq(StringUtils.isNotEmpty(carInfoEntity.getNavigation()), CarInfoDO::getNavigation, carInfoEntity.getNavigation())
                .eq(carInfoEntity.getOverload() != null, CarInfoDO::getOverload, carInfoEntity.getOverload());
        if (StringUtils.isNotNull(carInfoEntity.getServiceId())) {
            if (carInfoEntity.getServiceId() == 0) {
                // 未上架 serviceId 为空，且绑定关系存在
                wrapper.isNull(CarInfoDO::getServiceId);
                wrapper.isNotNull(CarInfoDO::getImei);
            } else {
                wrapper.eq(CarInfoDO::getServiceId, carInfoEntity.getServiceId());
            }
        }
        wrapper.between(StringUtils.isNotNull(carInfoEntity.getStartTime()) && StringUtils.isNotNull(carInfoEntity.getEndTime()),
                CarInfoDO::getBindTime, carInfoEntity.getStartTime(), carInfoEntity.getEndTime());
        if (StringUtils.isNotEmpty(carInfoEntity.getImeis())) {
            wrapper.in(CarInfoDO::getImeiMac, carInfoEntity.getImeis());
        }
        /**
         * 筛选有无头盔
         */
        if ("1".equals(carInfoEntity.getIzHelmet())) {
            wrapper.ne(CarInfoDO::getHelmet, "");
        } else if ("0".equals(carInfoEntity.getIzHelmet())) {
            wrapper.eq(CarInfoDO::getHelmet, "");
        }
        if (StringUtils.isNotNull(carInfoEntity.getCreateTime())) {
            wrapper.between(CarInfoDO::getCreatedAt,
                    DateUtils.startOfDay(carInfoEntity.getCreateTime()), DateUtils.endOfDay(carInfoEntity.getCreateTime()));
        }
        return wrapper;
    }

    /**
     * 新增车辆
     *
     * @param carInfoEntity 车辆信息
     * @return 更新条数
     */
    private Integer insert(CarInfoEntity carInfoEntity) {
        CarIncrementIdDO carIdDo = carIncrementIdMapper.selectOne(new LambdaQueryWrapper<>());
        carIdDo.setCarId(new IncreaseLongId(carIdDo.getCarId()).next());
        carInfoEntity.setCarId(carIdDo.getCarId() + "");
        carInfoMapper.insert(ConvertorHelper.copyProperties(carInfoEntity, CarInfoDO.class));
        // 更新ID表
        return carIncrementIdMapper.updateById(carIdDo);
    }

    private void addEmployeeOperation(String carId, Double lng, Double lat, String operationType) {
        EmployeeTrackEntity employeeTrackEntity = new EmployeeTrackEntity();
        List<List<Double>> PointList = new ArrayList<>();
        if (!Objects.isNull(lat) || !Objects.isNull(lng)) {
            List<Double> point = new ArrayList<>();
            point.add(lng);
            point.add(lat);
            PointList.add(point);
        }
        List<String> carIds = new ArrayList<>();
        carIds.add(carId);
        employeeTrackEntity.setUserPin(CommandContextHolder.getPin()).setCarIds(JsonUtils.toJson(carIds)).setOperationType(operationType)
                .setPointList(JsonUtils.toJson(PointList));
        employeeTrackGateway.creat(employeeTrackEntity);
    }

    @Override
    public void carBindPartKafka(String carId, String imei, Integer izBindHelmet) {
        carInfoProducer.carBindPartKafka(new CarBindPartKafkaDto()
                .setCarId(carId)
                .setImei(imei)
                .setIzBindHelmet(izBindHelmet)
                .setTraceId(CommandContextHolder.getCommandContext().getTraceId())
                .setTenantId(CommandContextHolder.getCommandContext().getTenantId())
        );
    }
}
