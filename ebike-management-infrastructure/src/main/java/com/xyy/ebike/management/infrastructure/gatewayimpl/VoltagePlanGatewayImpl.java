package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.JsonUtils;
import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.CarInfoEntity;
import com.xyy.ebike.management.domain.entity.VoltagePlanEntity;
import com.xyy.ebike.management.domain.gateway.VoltagePlanGateway;
import com.xyy.ebike.management.infrastructure.convertor.PageConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BatteryTypeDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarInfoDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.VoltagePlanDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.BatteryTypeMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarInfoMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.VoltagePlanMapper;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.redis.RedisMapper;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 电压方案
 *
 * @author wxd
 * @date 2021-10-27 09:11
 */
@Slf4j
@Service
public class VoltagePlanGatewayImpl implements VoltagePlanGateway {

    private static final String DEFAULT_NAME = "48v锂电默认";
    private static final Integer DEFAULT_FULL_CHANGE_MIL = 60;
    private static final String DEFAULT_BATTERY_TYPE = "48V";
    private static final Integer DEFAULT_CHANGE_SEU = 40;
    private static final Integer DEFAULT_MOVE_LOW_CHANGE = 5;
    private static final Integer DEFAULT_STATIC_LOW_CHANGE = 12;

    @Resource
    private VoltagePlanMapper voltagePlanMapper;

    @Resource
    private BatteryTypeMapper batteryTypeMapper;

    @Resource
    private RedisMapper redisMapper;

    @Resource
    private CarInfoMapper carInfoMapper;

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.VOLTAGE_ADD)
    public Integer add(VoltagePlanEntity voltagePlanEntity) {
        VoltagePlanDO voltagePlanDO = ConvertorHelper.copyProperties(voltagePlanEntity, VoltagePlanDO.class);
        int count = voltagePlanMapper.insert(voltagePlanDO);
        updateRedisDetail(voltagePlanDO);
        return count;
    }

    @JProfiler
    @Override
    public void addDefault() {
        VoltagePlanEntity voltagePlanEntity = new VoltagePlanEntity();
        voltagePlanEntity.setName(DEFAULT_NAME).setBatteryType(DEFAULT_BATTERY_TYPE).setFullChangeMileage(DEFAULT_FULL_CHANGE_MIL)
                .setChangeSuccessThreshold(DEFAULT_CHANGE_SEU).setMoveLowChangePercent(DEFAULT_MOVE_LOW_CHANGE)
                .setStaticLowChangePercent(DEFAULT_STATIC_LOW_CHANGE);
        this.add(voltagePlanEntity);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.VOLTAGE_UPDATE)
    public Integer update(VoltagePlanEntity voltagePlanEntity) {
        VoltagePlanDO voltagePlanDO = ConvertorHelper.copyProperties(voltagePlanEntity, VoltagePlanDO.class);
        int count = voltagePlanMapper.updateById(voltagePlanDO);
        updateRedisDetail(voltagePlanDO);
        return count;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.VOLTAGE_DELETE)
    public Integer delete(Long id) {
        // 删除前，校验是否绑定车辆
        if (carInfoMapper.selectOne(new LambdaQueryWrapper<CarInfoDO>().eq(CarInfoDO::getVoltagePlanId, id).last("limit 1")) != null) {
            throw new BizException(ManagementMsgCode.VOLTAGE_PLAN_USED);
        }
        String key = ManagementRedisKey.VOLTAGE_PLAN_DETAILS_BY_ID.format(CommandContextHolder.getCommandContext().getTenantId(), id);
        redisMapper.delete(key);
        return voltagePlanMapper.delete(new LambdaQueryWrapper<VoltagePlanDO>().eq(VoltagePlanDO::getId, id));
    }

    @Override
    public VoltagePlanEntity getById(Long id) {
        return detailById(id);
    }

    @JProfiler
    @Override
    public List<VoltagePlanEntity> getByIds(List<Long> ids) {
        List<VoltagePlanEntity> list = new ArrayList<>();
        for (Long id : ids) {
            list.add(detailById(id));
        }
        return list;
    }

    @JProfiler
    @Override
    public VoltagePlanEntity getByType(String type) {
        return ConvertorHelper.copyProperties(voltagePlanMapper.selectOne(new LambdaQueryWrapper<VoltagePlanDO>().eq(VoltagePlanDO::getBatteryType, type)), VoltagePlanEntity.class);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.VOLTAGE_PAGE)
    public PageDTO<VoltagePlanEntity> page(PageQuery pageQuery) {
        Page<VoltagePlanDO> page = voltagePlanMapper.selectPage(new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize()), new QueryWrapper<VoltagePlanDO>());
        return PageConvertorHelper.convert(page, VoltagePlanEntity.class);
    }

    private VoltagePlanEntity detailById(Long id) {
        String key = ManagementRedisKey.VOLTAGE_PLAN_DETAILS_BY_ID.format(CommandContextHolder.getCommandContext().getTenantId(), id);
        String planDetails = redisMapper.get(key);
        try {
            if (planDetails != null) {
                return JsonUtils.fromJson(planDetails, VoltagePlanEntity.class);
            }
        } catch (Exception e) {
            log.warn("get voltage plan details from redis by id and convert to VoltagePlanEntity fail", e);
        }
        VoltagePlanDO voltagePlanDO = voltagePlanMapper.selectOne(new LambdaQueryWrapper<VoltagePlanDO>()
                .eq(VoltagePlanDO::getId, id));
        if (voltagePlanDO == null) {
            throw new BizException(ManagementMsgCode.VOLTAGE_PLAN_ID_ERROR);
        }
        redisMapper.set(key, JsonUtils.toJson(voltagePlanDO));
        return ConvertorHelper.copyProperties(voltagePlanDO, VoltagePlanEntity.class);
    }

    private boolean updateRedisDetail(VoltagePlanDO voltagePlanDO) {
        LambdaQueryWrapper<VoltagePlanDO> wrapper = new LambdaQueryWrapper<VoltagePlanDO>()
                .eq(StringUtils.isNotNull(voltagePlanDO.getId()), VoltagePlanDO::getId, voltagePlanDO.getId());
        VoltagePlanDO voltagePlanInfo = voltagePlanMapper.selectOne(wrapper);
        String key = ManagementRedisKey.VOLTAGE_PLAN_DETAILS_BY_ID.format(CommandContextHolder.getCommandContext().getTenantId(), voltagePlanDO.getId());
        redisMapper.set(key, JsonUtils.toJson(voltagePlanInfo));
        return true;
    }

    @JProfiler
    @Override
    public String getVolMapEleByRedisOrDB(String type) {
        // 从redis中获取映射关系
        String key = ManagementRedisKey.NEW_BATTERY_MODEL.format(CommandContextHolder.getTenantId(), type);
        String voltageMapElectricity = redisMapper.get(key);
        if (StringUtils.isNotEmpty(voltageMapElectricity)) {
            return voltageMapElectricity;
        }
        // redis没有在mysql里取
        BatteryTypeDO batteryTypeDO = batteryTypeMapper.selectOne(new LambdaQueryWrapper<BatteryTypeDO>().eq(BatteryTypeDO::getName, type));
        if (StringUtils.isNull(batteryTypeDO) || StringUtils.isEmpty(batteryTypeDO.getVoltageMapElectricity())) {
            // 都没有抛异常并输出日志
            log.info("该电池类型不存在：{}", type);
            throw new BizException(ManagementMsgCode.BATTERY_TYPE_NOT_EXISTS);
        }
        voltageMapElectricity = batteryTypeDO.getVoltageMapElectricity();
        redisMapper.set(key, voltageMapElectricity);
        return voltageMapElectricity;
    }

    @Override
    public Integer computePercent(String type, Integer voltage) {
        Double newVoltage = voltage / 1000D;
        // 从redis中获取映射关系
        String voltageMapElectricity = getVolMapEleByRedisOrDB(type);
        // 准备计算数据
        JSONArray voltageMapElectricityJson = JSON.parseArray(voltageMapElectricity);
        List<Double> voltageList = new ArrayList<>();
        for (int i = 0; i < voltageMapElectricityJson.size(); i++) {
            JSONObject oj = voltageMapElectricityJson.getJSONObject(i);
            voltageList.add(Double.parseDouble(oj.get("voltage").toString()));
        }
        // 存储旧的顺序 方便定位电压所在下标
        List<Double> oldVoltageList = new ArrayList<>(voltageList);
        // voltageArr必须为倒序 第一个元素值比最后一个小则需要逆序
        if (voltageList.get(0) < voltageList.get(voltageList.size() - 1)) {
            Collections.reverse(voltageList);
        }
        int start = 0;
        int end = voltageList.size();
        // 进行计算得出电量值  voltageArr必须为倒序
        Double voltageValue = binarySearch(start, end, voltageList, newVoltage);
        return new BigDecimal(voltageMapElectricityJson.getJSONObject(oldVoltageList.indexOf(voltageValue)).get("electricity").toString())
                .setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
    }

    @JProfiler
    @Override
    public List<VoltagePlanEntity> list(VoltagePlanEntity entity) {
        LambdaQueryWrapper wrapper = new LambdaQueryWrapper();
        return ConvertorHelper.convert(voltagePlanMapper.selectList(wrapper), VoltagePlanEntity.class);
    }

    @Override
    @OptLog(businessType = OperationTypeEnum.CAR_CHANGE_VOLTAGE)
    public Boolean carChangeVoltagePlan(CarInfoEntity carInfoEntity) {
        return true;
    }

    /**
     * 递归获取电池百分比
     *
     * @param start
     * @param end
     * @param voltageList
     * @param voltage
     * @return
     */
    private Double binarySearch(Integer start, Integer end, List<Double> voltageList, Double voltage) {
        // 如果电压比最小的都小 直接返回最小的电压映射
        if (voltage < voltageList.get(end - 1)) {
            return voltageList.get(end - 1);
        }
        if (start + 1 == end) {
            Double startDiff = Math.abs(voltageList.get(start) - voltage);
            Double endDiff = Math.abs(voltageList.get(end) - voltage);
            return (startDiff - endDiff) > 0 ? voltageList.get(end) : voltageList.get(start);
        }
        int middleIndex = (int) Math.ceil((start + end) / 2);
        Double middleValue = voltageList.get(middleIndex);
        if (voltage < middleValue) {
            start = middleIndex;
        } else if (voltage > middleValue) {
            end = middleIndex;
        } else {
            return middleValue;
        }
        return binarySearch(start, end, voltageList, voltage);
    }
}
