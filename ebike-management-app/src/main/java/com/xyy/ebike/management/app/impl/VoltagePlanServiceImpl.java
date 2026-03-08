package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.Assert;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.api.clientobject.CarRestBatteryCO;
import com.xyy.ebike.management.api.clientobject.VoltagePlanCo;
import com.xyy.ebike.management.api.dto.CarRestBatteryCmd;
import com.xyy.ebike.management.api.dto.ImeiCmd;
import com.xyy.ebike.management.api.dto.VoltagePlanCmd;
import com.xyy.ebike.management.app.VoltagePlanService;
import com.xyy.ebike.management.app.utils.BatteryTypeCompute;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.CarInfoEntity;
import com.xyy.ebike.management.domain.entity.StorageBatteryEntity;
import com.xyy.ebike.management.domain.entity.VoltagePlanEntity;
import com.xyy.ebike.management.domain.entity.ZtBatteryInfoDataEntity;
import com.xyy.ebike.management.domain.gateway.BatteryGateway;
import com.xyy.ebike.management.domain.gateway.CarInfoGateway;
import com.xyy.ebike.management.domain.gateway.VoltagePlanGateway;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 电压方案服务实现类
 *
 * @author wxd
 * @date 2021-10-26 17:55
 */
@Service
@Slf4j
public class VoltagePlanServiceImpl implements VoltagePlanService {

    @Autowired
    private VoltagePlanGateway voltagePlanGateway;

    @Autowired
    private CarInfoGateway carInfoGateway;

    @Autowired
    private BatteryTypeCompute batteryTypeCompute;

    @Autowired
    private BatteryGateway batteryGateway;

    @JProfiler
    @Override
    public Integer add(VoltagePlanCmd voltagePlanCmd) {
        return voltagePlanGateway.add(ConvertorHelper.copyProperties(voltagePlanCmd, VoltagePlanEntity.class));
    }

    @JProfiler
    @Override
    public Integer update(VoltagePlanCmd voltagePlanCmd) {
        return voltagePlanGateway.update(ConvertorHelper.copyProperties(voltagePlanCmd, VoltagePlanEntity.class));
    }

    @JProfiler
    @Override
    public Integer delete(Long id) {
        return voltagePlanGateway.delete(id);
    }

    @JProfiler
    @Override
    public PageDTO<VoltagePlanCo> page(PageQuery pageQuery) {
        return ConvertorHelper.convert(voltagePlanGateway.page(pageQuery), VoltagePlanCo.class);
    }

    @JProfiler
    @Override
    public Integer bind(Long id, String[] carIds) {
        return carInfoGateway.bindVoltagePlan(id, carIds);
    }

    @Override
    public CarRestBatteryCO getRestBattery(CarRestBatteryCmd cmd) {
        Double restBattery = cmd.getRestBattery();
        // 用imei获取车辆信息
        log.debug("get restBattery start:{}", JsonUtils.toJson(cmd));
        CarInfoEntity carInfoEntity = carInfoGateway.getByImei(cmd.getImei());
        if (StringUtils.isNull(carInfoEntity) || StringUtils.isNull(carInfoEntity.getCarId())) {
            throw new BizException(ManagementMsgCode.IMEI_CAR_NOT_BIND);
        }
        VoltagePlanEntity voltagePlanEntity = null;
        // 车辆信息中存在sn信息，从缓存中查询 赋值电量
        if (!StringUtils.isEmpty(carInfoEntity.getBatterySn())) {
            ZtBatteryInfoDataEntity ztBatteryInfoBySn = batteryGateway.getZtBatteryInfoBySn(carInfoEntity.getBatterySn());
            if (ztBatteryInfoBySn != null) {
                log.debug("zt battery info {}", ztBatteryInfoBySn.toString());
                if (ztBatteryInfoBySn.getRemain() != null) {
                    restBattery = ztBatteryInfoBySn.getRemain().doubleValue();
                }
            } else {
                // 获取电池的电压方案
                StorageBatteryEntity infoBySn = batteryGateway.getInfoBySn(carInfoEntity.getBatterySn());
                if (infoBySn != null && infoBySn.getVoltagePlanId() != null) {
                    voltagePlanEntity = voltagePlanGateway.getById(infoBySn.getVoltagePlanId());
                }
            }
        }
        if(voltagePlanEntity == null){
            if (StringUtils.isNull(carInfoEntity.getVoltagePlanId())) {
                // 电压方案为空走默认电压方案 48V
                log.debug("default voltage plan:{}", cmd.getImei());
                voltagePlanEntity = voltagePlanGateway.getByType("48V");
            } else {
                // 根据电压方案id获取电压类型
                log.debug("get voltage plan:{}", cmd.getImei());
                voltagePlanEntity = voltagePlanGateway.getById(carInfoEntity.getVoltagePlanId());
            }
        }
        if (StringUtils.isNull(restBattery)) {
            String type = voltagePlanEntity.getBatteryType();
            log.debug("battery type:{}", type);
            // 得到电压方案后计算剩余电量
            log.debug("getRestBattery voltage: {}", cmd.getVoltage());
            restBattery = batteryTypeCompute.batteryType4cellNum(type, cmd.getVoltage());
            log.debug("getRestBattery restBattery: {}", restBattery);
            restBattery = restBattery > 0 ? restBattery : 0;
            if (restBattery > 100) {
                restBattery = 100D;
            }
        }

        // 计算剩余里程
        Double restItinerary = restBattery / 100 * voltagePlanEntity.getFullChangeMileage();
        CarRestBatteryCO carRestBatteryCO = new CarRestBatteryCO();
        carRestBatteryCO.setImei(cmd.getImei()).setCarId(carInfoEntity.getCarId())
                .setRestBattery(restBattery.intValue()).setVoltagePlanId(carInfoEntity.getVoltagePlanId()).setRestItinerary(restItinerary.intValue())
                .setMoveLowChangePercent(voltagePlanEntity.getMoveLowChangePercent()).setStaticLowChangePercent(voltagePlanEntity.getStaticLowChangePercent());
        return carRestBatteryCO;
    }

    @JProfiler
    @Override
    public VoltagePlanCo getById(Long id) {
        return ConvertorHelper.copyProperties(voltagePlanGateway.getById(id), VoltagePlanCo.class);
    }

    @JProfiler
    @Override
    public List<VoltagePlanCo> list(VoltagePlanCmd cmd) {
        return ConvertorHelper.convert(voltagePlanGateway.list(ConvertorHelper.copyProperties(cmd, VoltagePlanEntity.class)), VoltagePlanCo.class);
    }

    @Override
    public VoltagePlanCo getByImei(ImeiCmd imeiCmd) {
        Assert.isTrue(!(StringUtils.isBlank(imeiCmd.getImei()) && StringUtils.isBlank(imeiCmd.getCarId())), ManagementMsgCode.PARAM_MISS);
        CarInfoEntity carQry = new CarInfoEntity();
        carQry.setCarId(imeiCmd.getCarId());
        carQry.setImei(imeiCmd.getImei());
        CarInfoEntity carInfoEntity = carInfoGateway.getCar(carQry);
        VoltagePlanEntity voltagePlanEntity = voltagePlanGateway.getById(carInfoEntity.getVoltagePlanId());
        return ConvertorHelper.copyProperties(voltagePlanEntity, VoltagePlanCo.class);
    }

}
