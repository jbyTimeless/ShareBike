package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.enums.BusAppConfigTypeEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.AppDataRoleDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarStatusRoleDO;
import com.xyy.ebike.management.domain.entity.MoveCarConfigEntity;
import com.xyy.ebike.management.domain.gateway.MoveCarGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.AppDataRoleMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarStatusRoleMapper;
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
public class MoveCarGatewayImpl implements MoveCarGateway {

    @Resource
    private CarStatusRoleMapper carStatusRoleMapper;

    @Resource
    private AppDataRoleMapper appDataRoleMapper;

    @JProfiler
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OptLog(businessType = OperationTypeEnum.MOVE_CAR_CONFIG_ADD)
    public Boolean addOrUpdate(MoveCarConfigEntity entity) {
        AppDataRoleDO domain = ConvertorHelper.copyProperties(entity, AppDataRoleDO.class).setType(BusAppConfigTypeEnum.MOVE_CAR.getCode());
        AppDataRoleDO appDataRoleDO = appDataRoleMapper.selectOne(new LambdaQueryWrapper<AppDataRoleDO>().eq(AppDataRoleDO::getRoleId, entity.getRoleId()).eq(AppDataRoleDO::getType, BusAppConfigTypeEnum.MOVE_CAR.getCode()));
        if (appDataRoleDO == null) {
            // add
            appDataRoleMapper.insert(domain);
        } else {
            // update
            domain.setId(appDataRoleDO.getId());
            appDataRoleMapper.updateById(domain);
        }
        // 车辆状态与角色的关联关系
        if (StringUtils.isNotNull(entity.getCarStatus())) {
            // 先删除,再添加
            saveOrUpdateCarStatusRole(entity.getCarStatus(), entity.getRoleId());
        }
        return true;
    }

    @JProfiler
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OptLog(businessType = OperationTypeEnum.MOVE_CAR_CONFIG_UPDATE)
    public Boolean update(MoveCarConfigEntity entity) {
        // 1.修改基本配置
        appDataRoleMapper.updateById(ConvertorHelper.copyProperties(entity, AppDataRoleDO.class));
        // 2.修改车辆状态配置
        if (StringUtils.isNotNull(entity.getCarStatus())) {
            // 2.1删除原有车辆状态方案
            saveOrUpdateCarStatusRole(entity.getCarStatus(), entity.getRoleId());
        }
        return true;
    }

    @Override
    public MoveCarConfigEntity get(Long roleId) {
        // 获取基础配置信息
        AppDataRoleDO appDataRoleDO = appDataRoleMapper.selectOne(new LambdaQueryWrapper<AppDataRoleDO>().eq(AppDataRoleDO::getRoleId, roleId).eq(AppDataRoleDO::getType, BusAppConfigTypeEnum.MOVE_CAR.getCode()));
        if (StringUtils.isNull(appDataRoleDO)) {
            return null;
        }
        // 获取电压配置信息
        List<CarStatusRoleDO> list = carStatusRoleMapper.selectList(new LambdaQueryWrapper<CarStatusRoleDO>().eq(CarStatusRoleDO::getRoleId, roleId));
        Integer[] carStatus = list.stream().map(CarStatusRoleDO::getCarStatus).collect(Collectors.toList()).toArray(Integer[]::new);
        return ConvertorHelper.copyProperties(appDataRoleDO, MoveCarConfigEntity.class).setCarStatus(carStatus);
    }

    private void saveOrUpdateCarStatusRole(Integer[] carStatus, Long roleId) {
        carStatusRoleMapper.delete(new LambdaQueryWrapper<CarStatusRoleDO>().eq(CarStatusRoleDO::getRoleId, roleId));
        for (int i = 0; i < carStatus.length; i++) {
            carStatusRoleMapper.insert(new CarStatusRoleDO().setRoleId(roleId).setCarStatus(carStatus[i]));
        }
    }
}
