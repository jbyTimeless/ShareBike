package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyy.ebike.management.domain.gateway.CarInfoRoleGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarInfoRoleDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarInfoRoleRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarInfoRoleMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarInfoRoleRecordMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2022-08-08 14:18
 */
@Service
public class CarInfoRoleGatewayImpl extends ServiceImpl<CarInfoRoleMapper, CarInfoRoleDO> implements CarInfoRoleGateway {

    @Resource
    private CarInfoRoleMapper carInfoRoleMapper;

    @Resource
    private CarInfoRoleRecordMapper carInfoRoleRecordMapper;

    @Override
    @Transactional
    public Boolean add(Set<String> carIdSet, Long roleId) {
        this.remove(new LambdaQueryWrapper<CarInfoRoleDO>().eq(CarInfoRoleDO::getRoleId, roleId));
        // 插入关联号段记录(先删除后插入)
        carInfoRoleRecordMapper.delete(new LambdaQueryWrapper<CarInfoRoleRecordDO>().eq(CarInfoRoleRecordDO::getRoleId,roleId));
        carInfoRoleRecordMapper.insert(new CarInfoRoleRecordDO().setRoleId(roleId).setType(1));
        ArrayList<CarInfoRoleDO> list = new ArrayList<>();
        carIdSet.forEach(carId -> {
            list.add(new CarInfoRoleDO().setRoleId(roleId).setCarId(carId));
        });
        this.saveBatch(list);
        return true;
    }

    @Override
    public Set<String> list(Collection<String> roleIds) {
        Set<Long> newRoleIds = carInfoRoleRecordMapper.selectList(new LambdaQueryWrapper<CarInfoRoleRecordDO>().in(CarInfoRoleRecordDO::getRoleId, roleIds))
                .stream().map(CarInfoRoleRecordDO::getRoleId).collect(Collectors.toSet());
        if(newRoleIds.isEmpty() || roleIds.containsAll(newRoleIds)){
            // 有角色id在记录表中无记录，则有记录是全部车辆，直接返回空
            return new HashSet<>();
        }
        return carInfoRoleMapper.selectList(new LambdaQueryWrapper<CarInfoRoleDO>().in(CarInfoRoleDO::getRoleId, roleIds)).stream()
                .map(info -> info.getCarId()).collect(Collectors.toSet());
    }

    @Override
    public Boolean delete(Long roleId) {
        carInfoRoleRecordMapper.delete(new LambdaQueryWrapper<CarInfoRoleRecordDO>().eq(CarInfoRoleRecordDO::getRoleId,roleId));
        carInfoRoleMapper.delete(new LambdaQueryWrapper<CarInfoRoleDO>().eq(CarInfoRoleDO::getRoleId,roleId));
        return true;
    }
}
