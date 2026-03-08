package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.MessageUtils;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.utils.JsonUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.ClientUserRepairEntity;
import com.xyy.ebike.management.domain.entity.RepairListEntity;
import com.xyy.ebike.management.domain.gateway.ClientUserRepairGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarInfoDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.RepairConfigDO;
import com.xyy.ebike.management.domain.entity.RepairConfigEntity;
import com.xyy.ebike.management.domain.gateway.RepairConfigGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarInfoMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.RepairConfigMapper;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.redis.RedisMapper;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/28 14:18
 */
@Slf4j
@Service
public class RepairConfigGatewayImpl implements RepairConfigGateway {

    @Resource
    private RepairConfigMapper repairConfigMapper;

    @Resource
    private CarInfoMapper carInfoMapper;

    @Resource
    private RedisMapper redisMapper;

    @Resource
    private ClientUserRepairGateway clientUserRepairGateway;

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.REPAIR_CONFIG_ADD)
    public Integer create(RepairConfigEntity entity) {
        setDefaultCarModel(entity);
        // 判断重复
        LambdaQueryWrapper<RepairConfigDO> wrapper = new LambdaQueryWrapper<>();
        if (repairConfigMapper.selectCount(wrapper.eq(RepairConfigDO::getContent, entity.getContent()).eq(RepairConfigDO::getCarModel, entity.getCarModel())) > 0) {
            throw new BizException(ManagementMsgCode.REPEAT_REPAIR_CONFIG);
        }
        // 删除redis缓存
        redisMapper.delete(ManagementRedisKey.REPAIRS_MODEL_V2.format(CommandContextHolder.getTenantId(), entity.getCarModel()));
        redisMapper.delete(ManagementRedisKey.OWN_PER_MODEL_REPAIRS_V2.format(CommandContextHolder.getTenantId()));
        redisMapper.delete(ManagementRedisKey.ALL_REPAIRS.format(CommandContextHolder.getTenantId()));
        return repairConfigMapper.insert(ConvertorHelper.copyProperties(entity, RepairConfigDO.class));
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.REPAIR_CONFIG_UPDATE)
    public Integer update(RepairConfigEntity entity) {
        setDefaultCarModel(entity);
        // 判断重复
        LambdaQueryWrapper<RepairConfigDO> wrapper = new LambdaQueryWrapper<>();
        RepairConfigDO config = repairConfigMapper.selectOne(wrapper.eq(RepairConfigDO::getContent, entity.getContent()).eq(RepairConfigDO::getCarModel, entity.getCarModel()));
        if (StringUtils.isNotNull(config) && entity.getId().equals(config.getId())) {
            throw new BizException(ManagementMsgCode.REPEAT_REPAIR_CONFIG);
        }
        // 删除redis缓存
        redisMapper.delete(ManagementRedisKey.REPAIRS_MODEL_V2.format(CommandContextHolder.getTenantId(), entity.getCarModel()));
        redisMapper.delete(ManagementRedisKey.OWN_PER_MODEL_REPAIRS_V2.format(CommandContextHolder.getTenantId()));
        redisMapper.delete(ManagementRedisKey.ALL_REPAIRS.format(CommandContextHolder.getTenantId()));
        return repairConfigMapper.updateById(ConvertorHelper.copyProperties(entity, RepairConfigDO.class));
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.REPAIR_CONFIG_DELETE)
    public Integer delete(Long id) {
        RepairConfigDO repairConfig = repairConfigMapper.selectById(id);
        if (StringUtils.isNotNull(repairConfig)) {
            redisMapper.delete(ManagementRedisKey.REPAIRS_MODEL_V2.format(CommandContextHolder.getTenantId(), repairConfig.getCarModel()));
            redisMapper.delete(ManagementRedisKey.OWN_PER_MODEL_REPAIRS_V2.format(CommandContextHolder.getTenantId()));
            redisMapper.delete(ManagementRedisKey.ALL_REPAIRS.format(CommandContextHolder.getTenantId()));
            return repairConfigMapper.deleteById(id);
        }
        return 0;
    }


    /**
     * @param carModel
     * @param minType  报修项类型值    type>=0 为系统配置公共的报修项   type=-1 为自定义报修项   type<-1  为中控自动报修项
     *                 查询条件为：type >= #{minType}
     * @return
     */
    public List<RepairConfigEntity> getCommonConfig(String carModel, Integer minType) {
        if (minType == null) {
            minType = -1;
        }
        carModel = isIllegalCarModel(carModel) ? carModel : "1";  // 非法车型默认调整为 二代车型
        List<RepairConfigEntity> result = repairConfigMapper.getCommonConfig("0", carModel, minType);
        result.forEach(RepairConfigEntity -> {
            RepairConfigEntity.setContent(MessageUtils.getLocaleMessage(RepairConfigEntity.getContent()));
        });
        log.info("select common repair config:{}", result);
        return result;
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.REPAIR_CONFIG_LIST)
    public List<RepairConfigEntity> getRepairsByModel(String carModel) {
        boolean illegalCarModel = isIllegalCarModel(carModel);
        carModel = illegalCarModel ? carModel : "1";  // 非法车型默认调整为 二代车型

        String key = ManagementRedisKey.REPAIRS_MODEL_V2.format(CommandContextHolder.getTenantId(), carModel);
        String result = redisMapper.get(key);
        log.debug("报修配置项查询 key={} result={}", key, result);
        if (StringUtils.isNotEmpty(result)) {
            return JsonUtils.fromJsonArray(result, RepairConfigEntity.class);
        }
        List<RepairConfigEntity> commonConfig = getCommonConfig(carModel, -1);
        List<RepairConfigEntity> ownConfig = ConvertorHelper.convert(
                repairConfigMapper.selectList(new LambdaQueryWrapper<RepairConfigDO>().eq(RepairConfigDO::getCarModel, carModel))
                , RepairConfigEntity.class);
        commonConfig.addAll(ownConfig);
        // 判断哪些报修项是C端用户可以使用的
        ClientUserRepairEntity entity = clientUserRepairGateway.getByCarModel(carModel);
        if (entity == null) {
            // 当前未配置，展示全部
            commonConfig.forEach(info -> info.setIzClientUserRepair(true));
        } else {
            commonConfig.forEach(info -> {
                if (entity.getRepairIds().contains(info.getId())) {
                    info.setIzClientUserRepair(true);
                }
            });
        }
        redisMapper.set(
                ManagementRedisKey.REPAIRS_MODEL_V2.format(CommandContextHolder.getTenantId(), carModel),
                JsonUtils.toJson(commonConfig),
                ManagementRedisKey.REPAIRS_MODEL_V2.getTimeout(),
                ManagementRedisKey.REPAIRS_MODEL_V2.getTimeUnit()
        );
        return commonConfig;
    }

    @JProfiler
    @Override
    public List<RepairListEntity> getOwnPerModelRepairs() {
        String result = redisMapper.get(ManagementRedisKey.OWN_PER_MODEL_REPAIRS_V2.format(CommandContextHolder.getTenantId()));
        if (StringUtils.isNotEmpty(result)) {
            return JsonUtils.fromJsonArray(result, RepairListEntity.class);
        }
        List<RepairListEntity> list = new ArrayList<>();

        // 获取车辆型号
        QueryWrapper<CarInfoDO> carWrapper = new QueryWrapper<>();
        carWrapper.select("DISTINCT model");
        carWrapper.isNotNull("model");
        //TODO 待优化
        List<CarInfoDO> carList = carInfoMapper.selectList(carWrapper);

        Set<String> carModelSet = new HashSet<>();
        carModelSet.add("1"); // 默认添加 二代车

        if (CollectionUtils.isNotEmpty(carList)) {
            for (CarInfoDO car : carList) {
                String model = car.getModel();
                if (!isIllegalCarModel(model)) {
                    continue;
                }
                carModelSet.add(model);
            }
        }
        carModelSet.forEach(model -> {
            RepairListEntity repair = new RepairListEntity();
            repair.setCarModel(model);
            repair.setList(getRepairsByModel(model));
            list.add(repair);
        });

        redisMapper.set(
                ManagementRedisKey.OWN_PER_MODEL_REPAIRS_V2.format(CommandContextHolder.getTenantId()),
                JsonUtils.toJson(result),
                ManagementRedisKey.OWN_PER_MODEL_REPAIRS_V2.getTimeout(),
                ManagementRedisKey.OWN_PER_MODEL_REPAIRS_V2.getTimeUnit()
        );

        return list;
    }

    @JProfiler
    @Override
    public List<RepairConfigEntity> getAllRepairConfig() {
        String key = ManagementRedisKey.ALL_REPAIRS.format(CommandContextHolder.getTenantId());
        String result = redisMapper.get(key);
//        log.info("getAllRepairConfig key={} result={}", key, result);
        if (StringUtils.isNotEmpty(result)) {
            return JsonUtils.fromJsonArray(result, RepairConfigEntity.class);
        }
        List<RepairConfigEntity> allRepairConfig = repairConfigMapper.getAllRepairConfig(CommandContextHolder.getTenantId());
        redisMapper.set(
                ManagementRedisKey.ALL_REPAIRS.format(CommandContextHolder.getTenantId()),
                JsonUtils.toJson(allRepairConfig),
                ManagementRedisKey.ALL_REPAIRS.getTimeout(),
                ManagementRedisKey.ALL_REPAIRS.getTimeUnit()
        );
        return allRepairConfig;
    }

    /**
     * 是否是合法的车型
     *
     * @param model
     * @return
     */
    private boolean isIllegalCarModel(String model) {
        if (StringUtils.isEmpty(model)) {
            return false;
        }
        return StringUtils.equalsAny(model, "0", "1", "2");
    }

    public void setDefaultCarModel(RepairConfigEntity entity) {
        if (entity != null && StringUtils.isEmpty(entity.getCarModel())) {
            entity.setCarModel("1");
        }
    }
}
