package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.common.enums.CarTagTaskTypeEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.CarTagRecordEntity;
import com.xyy.ebike.management.domain.entity.HasAllTypeRecordEntity;
import com.xyy.ebike.management.domain.entity.HasRecordEntity;
import com.xyy.ebike.management.domain.gateway.CarTagRecordGateway;
import com.xyy.ebike.management.domain.query.CarTagRecordDomainPageQuery;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.CarTagRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.HasAllTypeRecord;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.HasRecord;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.CarTagRecordMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.CarInfoProducer;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto.CarTagItem;
import com.xyy.ebike.management.infrastructure.gatewayimpl.mq.dto.CarTagKafkaDto;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.operation.CarTagTaskAddItemCo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/23 17:15
 */
@Service
@Slf4j
public class CarTagRecordGatewayImpl implements CarTagRecordGateway {

    @Resource
    private CarTagRecordMapper carTagRecordMapper;

    @Resource
    private CarInfoProducer carInfoProducer;

    @Override
    public PageDTO<CarTagRecordEntity> page(CarTagRecordDomainPageQuery carTagRecordDomainPageQuery) {
        Page page = new Page(carTagRecordDomainPageQuery.getPageNum(), carTagRecordDomainPageQuery.getPageSize());
        LambdaQueryWrapper<CarTagRecordDO> queryWrapper = new LambdaQueryWrapper<CarTagRecordDO>()
                .eq(CarTagRecordDO::getServiceId, carTagRecordDomainPageQuery.getServiceId())
                .in(CollectionUtils.isNotEmpty(carTagRecordDomainPageQuery.getOpPin()), CarTagRecordDO::getCreatedPin, carTagRecordDomainPageQuery.getOpPin())
                .in(CollectionUtils.isNotEmpty(carTagRecordDomainPageQuery.getCancelPin()), CarTagRecordDO::getCancelPin, carTagRecordDomainPageQuery.getCancelPin())
                .eq(carTagRecordDomainPageQuery.getTypeId() != null, CarTagRecordDO::getTypeId, carTagRecordDomainPageQuery.getTypeId())
                .eq(StringUtils.isNotEmpty(carTagRecordDomainPageQuery.getCarId()), CarTagRecordDO::getCarId, carTagRecordDomainPageQuery.getCarId())
                .ge(carTagRecordDomainPageQuery.getStartTime() != null, CarTagRecordDO::getCreatedAt, carTagRecordDomainPageQuery.getStartTime())
                .le(carTagRecordDomainPageQuery.getEndTime() != null, CarTagRecordDO::getCreatedAt, carTagRecordDomainPageQuery.getEndTime())
                .ge(carTagRecordDomainPageQuery.getCancelStartTime() != null, CarTagRecordDO::getCancelAt, carTagRecordDomainPageQuery.getCancelStartTime())
                .le(carTagRecordDomainPageQuery.getCancelEndTime() != null, CarTagRecordDO::getCancelAt, carTagRecordDomainPageQuery.getCancelEndTime());
        if (carTagRecordDomainPageQuery.getIzHaveTask() != null && carTagRecordDomainPageQuery.getIzHaveTask()) {
            queryWrapper.and(i -> i.in(CarTagRecordDO::getAlarmTaskState, 1, 2).or().in(CarTagRecordDO::getFixTaskState, 1, 2).or().in(CarTagRecordDO::getMoveTaskState, 1, 2));
        }
        if (carTagRecordDomainPageQuery.getIzHaveTask() != null && !carTagRecordDomainPageQuery.getIzHaveTask()) {
            queryWrapper.eq(CarTagRecordDO::getAlarmTaskState, 0).eq(CarTagRecordDO::getFixTaskState, 0).eq(CarTagRecordDO::getMoveTaskState, 0);
        }
        queryWrapper.orderByDesc(CarTagRecordDO::getCreatedAt);
        PageDTO convert = ConvertorHelper.convert(carTagRecordMapper.selectPage(page, queryWrapper), CarTagRecordEntity.class);
        return convert;
    }

    @Override
    public Boolean izHaveCreateTask(List<Long> ids) {
        Long aLong = carTagRecordMapper.selectCount(new LambdaQueryWrapper<CarTagRecordDO>()
                .in(CarTagRecordDO::getId, ids)
                .and(n -> n.eq(CarTagRecordDO::getAlarmTaskState, 1).or().eq(CarTagRecordDO::getFixTaskState, 1).or().eq(CarTagRecordDO::getMoveTaskState, 1))
        );
        return aLong > 0;
    }

    @Override
    public Integer carTagRecordDel(List<Long> ids) {
        return carTagRecordMapper.update(null, new LambdaUpdateWrapper<CarTagRecordDO>()
                .in(CarTagRecordDO::getId, ids)
                .set(CarTagRecordDO::getIzCancel, true)
                .set(CarTagRecordDO::getCancelAt, LocalDateTime.now())
                .set(CarTagRecordDO::getCancelPin, CommandContextHolder.getPin())
        );
    }

    @Override
    public List<String> haveRecordCarList(Long serviceId, Integer typeId, List<String> carIds) {
        List<CarTagRecordDO> carTagRecordDOS = carTagRecordMapper.selectList(new LambdaQueryWrapper<CarTagRecordDO>()
                .eq(CarTagRecordDO::getServiceId, serviceId)
                .eq(CarTagRecordDO::getTypeId, typeId)
                .in(CarTagRecordDO::getCarId, carIds)
                .eq(CarTagRecordDO::getIzCancel, false)
        );
        return carTagRecordDOS.stream().map(CarTagRecordDO::getCarId).collect(Collectors.toList());
    }

    @Override
    public List<HasRecordEntity> haveRecordCarListByTypes(Long serviceId, List<Integer> typeId, List<String> carIds) {
        List<HasRecord> hasRecords = carTagRecordMapper.haveRecordCarListByTypes(serviceId, carIds, typeId);
        List<HasRecordEntity> collect = hasRecords.stream().map(item -> {
            HasRecordEntity entity = new HasRecordEntity();
            entity.setTypeId(item.getTypeId());
            entity.setCarIds(item.getCarIds());
            return entity;
        }).collect(Collectors.toList());
        return collect;
    }

    @Override
    public Integer carTagRecordAdd(Long serviceId, Long areaId, Integer typeId, List<String> carIds, List<String> imeis) {
        List<CarTagRecordDO> carTagRecordDOS = new ArrayList<>();
        List<CarTagTaskAddItemCo> resultData = new ArrayList<>();
        log.info("create car tag task res:{}", resultData);
        if (CollectionUtils.isEmpty(resultData)) {
            for (String carId : carIds) {
                CarTagRecordDO carTagRecordDO = new CarTagRecordDO().setServiceId(serviceId).setTypeId(typeId).setCarId(carId).setFixTaskState(0).setAlarmTaskState(0).setMoveTaskState(0).setIzCancel(false);
                carTagRecordDOS.add(carTagRecordDO);
            }
        } else {
            Map<String, CarTagTaskAddItemCo> carTagTaskMap = resultData.stream().collect(Collectors.toMap(CarTagTaskAddItemCo::getCarId, v -> v, (v1, v2) -> v1));
            for (String carId : carIds) {
                CarTagRecordDO carTagRecordDO = new CarTagRecordDO().setServiceId(serviceId).setTypeId(typeId).setCarId(carId).setFixTaskState(0).setAlarmTaskState(0).setMoveTaskState(0).setIzCancel(false);
                CarTagTaskAddItemCo carTagTaskAddItemCo = carTagTaskMap.get(carId);
                if (carTagTaskAddItemCo != null) {
                    if (carTagTaskAddItemCo.getAlarmTaskId() != null) {
                        carTagRecordDO.setAlarmTaskId(carTagTaskAddItemCo.getAlarmTaskId()).setAlarmTaskState(1);
                    }
                    if (carTagTaskAddItemCo.getFixTaskId() != null) {
                        carTagRecordDO.setFixTaskId(carTagTaskAddItemCo.getFixTaskId()).setFixTaskState(1);
                    }
                    if (carTagTaskAddItemCo.getMoveTaskId() != null) {
                        carTagRecordDO.setMoveTaskId(carTagTaskAddItemCo.getMoveTaskId()).setMoveTaskState(1);
                    }
                }
                carTagRecordDOS.add(carTagRecordDO);
            }
        }
        return carTagRecordMapper.insertBatchSomeColumn(carTagRecordDOS);
    }

    @Override
    public Integer carTagRecordAddList(Long serviceId, Long areaId, List<HasRecordEntity> list) {
        List<CarTagRecordDO> carTagRecordDOS = new ArrayList<>();
        List<CarTagTaskAddItemCo> resultData = new ArrayList<>();
        log.info("create car tag task res:{}", resultData);
        if (CollectionUtils.isEmpty(resultData)) {
            for (HasRecordEntity hasRecordEntity : list) {
                for (String carId : hasRecordEntity.getCarIds()) {
                    CarTagRecordDO carTagRecordDO = new CarTagRecordDO().setServiceId(serviceId).setTypeId(hasRecordEntity.getTypeId()).setCarId(carId).setFixTaskState(0).setAlarmTaskState(0).setMoveTaskState(0).setIzCancel(false);
                    carTagRecordDOS.add(carTagRecordDO);
                }
            }
        } else {
            for (HasRecordEntity hasRecordEntity : list) {
                for (String carId : hasRecordEntity.getCarIds()) {
                    CarTagRecordDO carTagRecordDO = new CarTagRecordDO().setServiceId(serviceId).setTypeId(hasRecordEntity.getTypeId()).setCarId(carId).setFixTaskState(0).setAlarmTaskState(0).setMoveTaskState(0).setIzCancel(false);
                    List<CarTagTaskAddItemCo> collect = resultData.stream().filter(item -> carId.equals(item.getCarId()) && hasRecordEntity.getTypeId().equals(item.getTypeId())).collect(Collectors.toList());
                    if (!CollectionUtils.isEmpty(collect)) {
                        CarTagTaskAddItemCo carTagTaskAddItemCo = collect.get(0);
                        if (carTagTaskAddItemCo.getAlarmTaskId() != null) {
                            carTagRecordDO.setAlarmTaskId(carTagTaskAddItemCo.getAlarmTaskId()).setAlarmTaskState(1);
                        }
                        if (carTagTaskAddItemCo.getFixTaskId() != null) {
                            carTagRecordDO.setFixTaskId(carTagTaskAddItemCo.getFixTaskId()).setFixTaskState(1);
                        }
                        if (carTagTaskAddItemCo.getMoveTaskId() != null) {
                            carTagRecordDO.setMoveTaskId(carTagTaskAddItemCo.getMoveTaskId()).setMoveTaskState(1);
                        }
                    }
                    carTagRecordDOS.add(carTagRecordDO);
                }
            }
        }
        /*//将已存在的相同的标签删除，重新插入相同的标签
        CarTagRecordDO carTagRecordDO = new CarTagRecordDO();
        carTagRecordDO.setIzDel(true);
        LambdaQueryWrapper<CarTagRecordDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(CarTagRecordDO::getCarId, carIds);
        wrapper.eq(CarTagRecordDO::getServiceId, serviceId);
        wrapper.eq(CarTagRecordDO::getIzCancel, false);
        wrapper.in(CarTagRecordDO::getTypeId, typeIds);
        int i = carTagRecordMapper.logicDeleteByWrapper(carTagRecordDO, wrapper);*/
        return carTagRecordMapper.insertBatchSomeColumn(carTagRecordDOS);
    }

    @Override
    public Boolean izHaveRecord(Integer typeId) {
        Long count = carTagRecordMapper.selectCount(new LambdaQueryWrapper<CarTagRecordDO>()
                .eq(CarTagRecordDO::getTypeId, typeId)
                .eq(CarTagRecordDO::getIzCancel, false)
        );
        return count > 0;
    }

    @Override
    public List<CarTagRecordEntity> recordListByIds(List<Long> ids) {
        List<CarTagRecordDO> carTagRecordDOS = carTagRecordMapper.selectBatchIds(ids);
        return ConvertorHelper.convert(carTagRecordDOS, CarTagRecordEntity.class);
    }

    @Override
    public List<CarTagRecordEntity> recordListByCarIds(List<String> carIds) {
        List<CarTagRecordDO> carTagRecordDOS = carTagRecordMapper.selectList(new LambdaQueryWrapper<CarTagRecordDO>().in(CarTagRecordDO::getCarId, carIds).eq(CarTagRecordDO::getIzCancel, false));
        return ConvertorHelper.convert(carTagRecordDOS, CarTagRecordEntity.class);
    }

    @Override
    public List<CarTagRecordEntity> recordListByCarTypeIds(List<Integer> carTagTypeIds) {
        List<CarTagRecordDO> carTagRecordDOS = carTagRecordMapper.selectList(new LambdaQueryWrapper<CarTagRecordDO>().in(CarTagRecordDO::getTypeId, carTagTypeIds).eq(CarTagRecordDO::getIzCancel, false));
        return ConvertorHelper.convert(carTagRecordDOS, CarTagRecordEntity.class);
    }

    @Override
    public Integer carTagRecordDel(String carId) {
        return carTagRecordMapper.update(null, new LambdaUpdateWrapper<CarTagRecordDO>()
                .eq(CarTagRecordDO::getCarId, carId)
                .eq(CarTagRecordDO::getIzCancel, false)
                .set(CarTagRecordDO::getIzCancel, true)
                .set(CarTagRecordDO::getCancelAt, LocalDateTime.now())
                .set(CarTagRecordDO::getCancelPin, CommandContextHolder.getPin())
        );
    }

    @Override
    public void carTagKafkaAsync(List<String> carIds, List<CarTagRecordEntity> carTagRecordEntities, Long serviceId) {
        CommandContext commandContext = CommandContextHolder.getCommandContext();
        String tenantId = commandContext.getTenantId();
        String traceId = commandContext.getTraceId();

        Map<String, List<CarTagRecordEntity>> collect = carTagRecordEntities.stream().collect(Collectors.groupingBy(CarTagRecordEntity::getCarId));
        CarTagKafkaDto carTagKafkaDto = new CarTagKafkaDto();
        List<CarTagItem> carTagItems = new ArrayList<>();
        for (String carId : carIds) {
            Set<Integer> typeIdList = collect.getOrDefault(carId, new ArrayList<>()).stream().map(CarTagRecordEntity::getTypeId).collect(Collectors.toSet());
            CarTagItem carTagItem = new CarTagItem().setCarId(carId).setTypeId(new ArrayList<>(typeIdList));
            carTagItems.add(carTagItem);
        }
        carTagKafkaDto.setTenantId(tenantId).setTraceId(traceId).setCarTagItems(carTagItems).setServiceId(serviceId);
        carInfoProducer.carTagStatus(carTagKafkaDto);
    }

    @Override
    public CarTagRecordEntity getByTaskId(Long taskId, Integer type) {
        CarTagRecordDO carTagRecordDO = carTagRecordMapper.selectOne(new LambdaQueryWrapper<CarTagRecordDO>()
                .eq(type.equals(CarTagTaskTypeEnum.ALARM.getCode()), CarTagRecordDO::getAlarmTaskId, taskId)
                .eq(type.equals(CarTagTaskTypeEnum.FIX.getCode()), CarTagRecordDO::getFixTaskId, taskId)
                .eq(type.equals(CarTagTaskTypeEnum.MOVE.getCode()), CarTagRecordDO::getMoveTaskId, taskId));

        return ConvertorHelper.copyProperties(carTagRecordDO, CarTagRecordEntity.class);
    }

    @Override
    public Integer updateCarTag(CarTagRecordEntity carTagRecordEntity) {
        CarTagRecordDO carTagRecordDO = ConvertorHelper.copyProperties(carTagRecordEntity, CarTagRecordDO.class);
        return carTagRecordMapper.update(new CarTagRecordDO(), new LambdaUpdateWrapper<CarTagRecordDO>()
                .eq(CarTagRecordDO::getId, carTagRecordDO.getId())
                .set(CarTagRecordDO::getFixTaskState, carTagRecordDO.getFixTaskState())
                .set(CarTagRecordDO::getAlarmTaskState, carTagRecordDO.getAlarmTaskState())
                .set(CarTagRecordDO::getMoveTaskState, carTagRecordDO.getMoveTaskState())
                .set(CarTagRecordDO::getIzCancel, carTagRecordDO.getIzCancel())
                .set(carTagRecordDO.getIzCancel(), CarTagRecordDO::getCancelAt, LocalDateTime.now())
                .set(carTagRecordDO.getIzCancel(), CarTagRecordDO::getCancelPin, CommandContextHolder.getPin())
        );
    }

    @Override
    public List<HasAllTypeRecordEntity> getHasAllTagRecord(Long serviceId, List<Integer> typeId, List<String> carIds) {
        List<HasAllTypeRecord> hasAllTypeRecords = carTagRecordMapper.havaRecordCarListByAllTypeIds(serviceId, carIds, typeId, typeId.size());
        return ConvertorHelper.convert(hasAllTypeRecords, HasAllTypeRecordEntity.class);
    }

    @Override
    public Integer carTagRecordDelBatch(Long serviceId, List<Integer> typeId, List<String> carIds) {
        LambdaUpdateWrapper<CarTagRecordDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(CarTagRecordDO::getIzCancel, true);
        wrapper.set(CarTagRecordDO::getCancelAt, LocalDateTime.now());
        String pin = CommandContextHolder.getPin();
        if (!pin.startsWith("b_")) {
            wrapper.set(CarTagRecordDO::getCancelPin, "System");
        } else {
            wrapper.set(CarTagRecordDO::getCancelPin, CommandContextHolder.getPin());
        }
        wrapper.eq(CarTagRecordDO::getIzCancel, false);
        wrapper.eq(CarTagRecordDO::getServiceId, serviceId);
        wrapper.in(CarTagRecordDO::getCarId, carIds);
        wrapper.in(CarTagRecordDO::getTypeId, typeId);
        wrapper.and(n -> n.eq(CarTagRecordDO::getAlarmTaskState, 0).or().eq(CarTagRecordDO::getFixTaskState, 0).or().eq(CarTagRecordDO::getMoveTaskState, 0));
        return carTagRecordMapper.update(new CarTagRecordDO(), wrapper);
    }

    @Override
    public List<CarTagRecordEntity> getByCarId(Long serviceId, String carId) {
        LambdaQueryWrapper<CarTagRecordDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CarTagRecordDO::getServiceId, serviceId)
                .eq(CarTagRecordDO::getCarId, carId)
                .eq(CarTagRecordDO::getIzCancel, false);
        List<CarTagRecordDO> carTagRecordDOS = carTagRecordMapper.selectList(wrapper);
        return ConvertorHelper.convert(carTagRecordDOS, CarTagRecordEntity.class);
    }

    @Override
    public void carTagRecordAddOneCar(Long serviceId, Long maintainAreaId, List<Integer> typeIds, String carId, String imei) {
        List<CarTagRecordDO> carTagRecordDOS = new ArrayList<>();
        List<HasRecordEntity> collect = typeIds.stream().map(n -> {
            HasRecordEntity hasRecordEntity = new HasRecordEntity();
            hasRecordEntity.setCarIds(Collections.singletonList(carId));
            hasRecordEntity.setImeis(Collections.singletonList(imei));
            hasRecordEntity.setTypeId(n);
            return hasRecordEntity;
        }).collect(Collectors.toList());

        List<CarTagTaskAddItemCo> resultData = new ArrayList<>();
        log.info("create car tag task res:{}", resultData);

        // 设置created_pin
        String pin = CommandContextHolder.getPin();
        if (!pin.startsWith("b_")) {
            CommandContext commandContext = CommandContextHolder.getCommandContext();
            commandContext.setPin("System");
        }

        if (CollectionUtils.isEmpty(resultData)) {
            for (Integer typeId : typeIds) {
                CarTagRecordDO carTagRecordDO = new CarTagRecordDO().setServiceId(serviceId).setTypeId(typeId).setCarId(carId).setFixTaskState(0).setAlarmTaskState(0).setMoveTaskState(0).setIzCancel(false);
                carTagRecordDOS.add(carTagRecordDO);
            }
        } else {
            Map<Integer, CarTagTaskAddItemCo> carTagTaskMap = resultData.stream().collect(Collectors.toMap(CarTagTaskAddItemCo::getTypeId, v -> v, (v1, v2) -> v1));
            for (Integer typeId : typeIds) {
                CarTagRecordDO carTagRecordDO = new CarTagRecordDO().setServiceId(serviceId).setTypeId(typeId).setCarId(carId).setFixTaskState(0).setAlarmTaskState(0).setMoveTaskState(0).setIzCancel(false);
                CarTagTaskAddItemCo carTagTaskAddItemCo = carTagTaskMap.get(typeId);
                if (carTagTaskAddItemCo != null) {
                    if (carTagTaskAddItemCo.getAlarmTaskId() != null) {
                        carTagRecordDO.setAlarmTaskId(carTagTaskAddItemCo.getAlarmTaskId()).setAlarmTaskState(1);
                    }
                    if (carTagTaskAddItemCo.getFixTaskId() != null) {
                        carTagRecordDO.setFixTaskId(carTagTaskAddItemCo.getFixTaskId()).setFixTaskState(1);
                    }
                    if (carTagTaskAddItemCo.getMoveTaskId() != null) {
                        carTagRecordDO.setMoveTaskId(carTagTaskAddItemCo.getMoveTaskId()).setMoveTaskState(1);
                    }
                }
                carTagRecordDOS.add(carTagRecordDO);
            }
        }
        carTagRecordMapper.insertBatchSomeColumn(carTagRecordDOS);
    }

}
