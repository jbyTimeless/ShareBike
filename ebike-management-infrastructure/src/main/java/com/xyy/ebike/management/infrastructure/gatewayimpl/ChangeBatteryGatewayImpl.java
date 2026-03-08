package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.enums.BusAppConfigTypeEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.AppDataRoleDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.VoltagePlanRoleDO;
import com.xyy.ebike.management.domain.entity.ChangeBatteryConfigEntity;
import com.xyy.ebike.management.domain.gateway.ChangeBatteryGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.AppDataRoleMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.VoltagePlanRoleMapper;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2021-11-22 10:58
 */
@Service
public class ChangeBatteryGatewayImpl implements ChangeBatteryGateway {

    @Resource
    private VoltagePlanRoleMapper voltagePlanRoleMapper;

    @Resource
    private AppDataRoleMapper appDataRoleMapper;

    @JProfiler
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OptLog(businessType = OperationTypeEnum.CHANGE_BATTERY_CONFIG_ADD)
    public Boolean addOrUpdate(ChangeBatteryConfigEntity entity) {
        AppDataRoleDO domain = ConvertorHelper.copyProperties(entity, AppDataRoleDO.class).setType(BusAppConfigTypeEnum.CHANGE_BATTERY.getCode());
        AppDataRoleDO appDataRoleDO = appDataRoleMapper.selectOne(new LambdaQueryWrapper<AppDataRoleDO>().eq(AppDataRoleDO::getRoleId, entity.getRoleId()).eq(AppDataRoleDO::getType, BusAppConfigTypeEnum.CHANGE_BATTERY.getCode()));
        if (appDataRoleDO == null) {
            // add
            appDataRoleMapper.insert(domain);
        } else {
            // update
            domain.setId(appDataRoleDO.getId());
            appDataRoleMapper.updateById(domain);
        }
        // 电压方案与角色的关联关系
        if (StringUtils.isNotNull(entity.getVoltagePlanIds())) {
            // 先删除,再新增
            saveOrUpdateVoltagePlanRole(entity.getVoltagePlanIds(), entity.getRoleId());
        }
        return true;
    }

    @JProfiler
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OptLog(businessType = OperationTypeEnum.CHANGE_BATTERY_CONFIG_UPDATE)
    public Boolean update(ChangeBatteryConfigEntity entity) {
        // 1.修改基本配置
        appDataRoleMapper.updateById(ConvertorHelper.copyProperties(entity, AppDataRoleDO.class));
        // 2.修改电压方案配置
        if (StringUtils.isNotNull(entity.getVoltagePlanIds())) {
            // 2.1删除原有电压方案配置
            saveOrUpdateVoltagePlanRole(entity.getVoltagePlanIds(), entity.getRoleId());
        }
        return true;
    }

    @Override
    public ChangeBatteryConfigEntity get(Long roleId) {
        // 获取基础配置信息
        AppDataRoleDO appDataRoleDO = appDataRoleMapper.selectOne(new LambdaQueryWrapper<AppDataRoleDO>().eq(AppDataRoleDO::getRoleId, roleId).eq(AppDataRoleDO::getType, BusAppConfigTypeEnum.CHANGE_BATTERY.getCode()));
        if (StringUtils.isNull(appDataRoleDO)) {
            return null;
        }
        // 获取电压配置信息
        List<VoltagePlanRoleDO> list = voltagePlanRoleMapper.selectList(new LambdaQueryWrapper<VoltagePlanRoleDO>().eq(VoltagePlanRoleDO::getRoleId, roleId));
        Long[] voltagePlanIds = list.stream().map(VoltagePlanRoleDO::getVoltagePlanId).collect(Collectors.toList()).toArray(Long[]::new);
        return ConvertorHelper.copyProperties(appDataRoleDO, ChangeBatteryConfigEntity.class).setVoltagePlanIds(voltagePlanIds);
    }

    private void saveOrUpdateVoltagePlanRole(Long[] voltagePlanIds, Long roleId) {
        voltagePlanRoleMapper.delete(new LambdaQueryWrapper<VoltagePlanRoleDO>().eq(VoltagePlanRoleDO::getRoleId, roleId));
        for (int i = 0; i < voltagePlanIds.length; i++) {
            voltagePlanRoleMapper.insert(new VoltagePlanRoleDO().setRoleId(roleId).setVoltagePlanId(voltagePlanIds[i]));
        }
    }

}
