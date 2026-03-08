package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.CarTagTypeEntity;
import com.xyy.ebike.management.domain.gateway.CarTagTypeGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarTagTypeDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarTagTypeMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/4/18 11:14
 */
@Service
public class CarTagTypeGatewayImpl implements CarTagTypeGateway {

    @Resource
    private CarTagTypeMapper carTagTypeMapper;

    @Override
    public List<CarTagTypeEntity> carTagTypeList(List<Integer> typeIds, Boolean izEnable) {
        List<CarTagTypeDO> carTagTypeDOS = carTagTypeMapper.selectList(new LambdaQueryWrapper<CarTagTypeDO>()
                .in(CollectionUtils.isNotEmpty(typeIds),CarTagTypeDO::getTypeId,typeIds)
                .eq(izEnable != null,CarTagTypeDO::getIzEnable,izEnable)
                .orderByDesc(CarTagTypeDO::getUpdatedAt));
        return ConvertorHelper.convert(carTagTypeDOS,CarTagTypeEntity.class);
    }

    @Override
    public CarTagTypeEntity getTagTypeByName(String name) {
        CarTagTypeDO carTagTypeDO = carTagTypeMapper.selectOne(new LambdaQueryWrapper<CarTagTypeDO>()
                        .eq(CarTagTypeDO::getName, name));
        return ConvertorHelper.copyProperties(carTagTypeDO,CarTagTypeEntity.class);
    }

    @Override
    public List<CarTagTypeEntity> carTagTypeListByTypeIds(List<Integer> typeIds) {
        List<CarTagTypeDO> carTagTypeDOS = carTagTypeMapper.selectList(new LambdaQueryWrapper<CarTagTypeDO>()
                .in(CarTagTypeDO::getTypeId, typeIds));
        return ConvertorHelper.convert(carTagTypeDOS,CarTagTypeEntity.class);
    }

    @Override
    public List<CarTagTypeEntity> carTagTypeListByTypeIdsHaveDel(List<Integer> typeIds) {
        List<CarTagTypeDO> carTagTypeDOS = carTagTypeMapper.carTagTypeListByTypeIdsHaveDel(typeIds);
        return ConvertorHelper.convert(carTagTypeDOS,CarTagTypeEntity.class);
    }

    @Override
    public void addCarTagType(String tagName,Boolean izEnable) {
       // 获取当前服务区下，最大的typeId与最大排序
        JSONObject maxSortAndTypeId = carTagTypeMapper.getMaxSortAndTypeId();
        Integer maxTypeId = Optional.ofNullable(maxSortAndTypeId).map(n -> n.getInteger("maxTypeId")).orElse(0);
        CarTagTypeDO carTagTypeDO = new CarTagTypeDO();
        carTagTypeDO.setName(tagName).setIzEnable(izEnable).setTypeId(maxTypeId +1);
        carTagTypeMapper.insert(carTagTypeDO);
    }

    @Override
    public void carTagTypeSort(List<CarTagTypeEntity> carTagTypeEntityList) {
        List<CarTagTypeDO> convert = ConvertorHelper.convert(carTagTypeEntityList, CarTagTypeDO.class);
        carTagTypeMapper.updateBatch(convert);
    }

    @Override
    public void deleteById(Integer id) {
        carTagTypeMapper.deleteById(id);
    }

    @Override
    public void deleteByTypeId(Integer typeId) {
        carTagTypeMapper.delete(new LambdaUpdateWrapper<CarTagTypeDO>().eq(CarTagTypeDO::getTypeId,typeId));
    }

    @Override
    public Long serviceCarTagTypeCount() {
        return carTagTypeMapper.selectCount(null);
    }

    @Override
    public List<CarTagTypeEntity> allCarTagType() {
        List<CarTagTypeDO> allCarTagType = carTagTypeMapper.getAllCarTagType(CommandContextHolder.getTenantId());
        return ConvertorHelper.convert(allCarTagType,CarTagTypeEntity.class);
    }

    @Override
    public void batchEnable(List<Integer> typeIds, Boolean izEnable) {
        carTagTypeMapper.update(new CarTagTypeDO(),new LambdaUpdateWrapper<CarTagTypeDO>().in(CarTagTypeDO::getTypeId,typeIds).set(CarTagTypeDO::getIzEnable,izEnable));
    }

    @Override
    public Integer deleteByTypeIdBatch(List<Integer> typeIds) {
        return carTagTypeMapper.delete(new LambdaUpdateWrapper<CarTagTypeDO>().in(CarTagTypeDO::getTypeId,typeIds).eq(CarTagTypeDO::getIzEnable,false));
    }

    @Override
    public void update(CarTagTypeEntity carTagTypeEntity) {
        CarTagTypeDO carTagTypeDO = ConvertorHelper.copyProperties(carTagTypeEntity, CarTagTypeDO.class);
        carTagTypeMapper.updateById(carTagTypeDO);
    }

    @Override
    public PageDTO<CarTagTypeEntity> carTagTypePage(int pageNum, int pageSize) {
        LambdaQueryWrapper<CarTagTypeDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(CarTagTypeDO::getUpdatedAt);
        wrapper.orderByDesc(CarTagTypeDO::getId);
        Page<CarTagTypeDO> page = carTagTypeMapper.selectPage(new Page(pageNum, pageSize),wrapper);
        return ConvertorHelper.convert(page,CarTagTypeEntity.class);
    }

    @Override
    public CarTagTypeEntity getByTypeId(Integer typeId) {
        CarTagTypeDO carTagTypeDO = carTagTypeMapper.selectOne(new LambdaQueryWrapper<CarTagTypeDO>()
                .eq(CarTagTypeDO::getTypeId,typeId).last("limit 1"));
        return ConvertorHelper.copyProperties(carTagTypeDO,CarTagTypeEntity.class);
    }

    @Override
    public List<Integer> checkEnableTags(List<Integer> typeIds) {
        List<CarTagTypeDO> carTagTypeDOS = carTagTypeMapper.selectList(new LambdaQueryWrapper<CarTagTypeDO>()
                .in(CarTagTypeDO::getTypeId, typeIds)
                .eq(CarTagTypeDO::getIzEnable, true)
        );
        if (CollectionUtils.isEmpty(carTagTypeDOS)){
            return null;
        }
        return carTagTypeDOS.stream().map(CarTagTypeDO::getTypeId).collect(Collectors.toList());
    }
}
