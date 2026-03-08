package com.xyy.ebike.management.app.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.google.common.collect.Lists;
import com.xyy.common.utils.Assert;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.CarTagRecordAddCo;
import com.xyy.ebike.management.api.clientobject.CarTagRecordCo;
import com.xyy.ebike.management.api.clientobject.CarTagRecordErrorCarIdListExcelCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.CarTagListQuery;
import com.xyy.ebike.management.api.query.CarTagRecordPageQuery;
import com.xyy.ebike.management.app.CarTagRecordService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.utils.DateUtils;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.domain.entity.*;
import com.xyy.ebike.management.domain.gateway.*;
import com.xyy.ebike.management.domain.query.CarTagRecordDomainPageQuery;
import com.xyy.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description
 * @date 2022/5/23 17:17
 */
@Service
@Slf4j
public class CarTagRecordServiceImpl implements CarTagRecordService {

    @Resource
    private CarTagRecordGateway carTagRecordGateway;

    @Resource
    private UserGateway userGateway;

    @Resource
    private CarTagTypeGateway carTagTypeGateway;

    @Resource
    private CarInfoGateway carInfoGateway;

    @Resource
    private FileGateway fileGateway;

    @Override
    public PageDTO<CarTagRecordCo> carTagRecordPage(CarTagRecordPageQuery carTagRecordPageQuery) {
        CarTagRecordDomainPageQuery carTagRecordDomainPageQuery = ConvertorHelper.copyProperties(carTagRecordPageQuery, CarTagRecordDomainPageQuery.class);
        // 根据OpName查询user_pin
        List<String> opPin = new ArrayList<>();
        if (StringUtils.isNotEmpty(carTagRecordPageQuery.getOpName()) || StringUtils.isNotEmpty(carTagRecordPageQuery.getOpPhone())) {
            if ("系统标记".equals(carTagRecordPageQuery.getOpName())){
                carTagRecordDomainPageQuery.setOpPin(Collections.singletonList("System"));
            }else {
                List<UserEntity> byNameAndPhone = userGateway.getByNameAndPhone(carTagRecordPageQuery.getOpName(), carTagRecordPageQuery.getOpPhone());
                if (CollectionUtils.isEmpty(byNameAndPhone)) {
                    return ConvertorHelper.copyProperties(carTagRecordPageQuery, PageDTO.class);
                }
                opPin = byNameAndPhone.stream().map(UserEntity::getPin).collect(Collectors.toList());
                carTagRecordDomainPageQuery.setOpPin(opPin);
            }
        }
        if (StringUtils.isNotEmpty(carTagRecordPageQuery.getCancelOpName())) {
            if ("系统取消".equals(carTagRecordPageQuery.getCancelOpName())){
                carTagRecordDomainPageQuery.setCancelPin(Collections.singletonList("System"));
            }else {
                List<String> cancelPin = new ArrayList<>();
                List<UserEntity> byNameAndPhone = userGateway.getByNameAndPhone(carTagRecordPageQuery.getCancelOpName(), null);
                if (CollectionUtils.isEmpty(byNameAndPhone)) {
                    return ConvertorHelper.copyProperties(carTagRecordPageQuery, PageDTO.class);
                }
                cancelPin = byNameAndPhone.stream().map(UserEntity::getPin).collect(Collectors.toList());
                carTagRecordDomainPageQuery.setCancelPin(cancelPin);
            }
        }
        // 根据TagName查询typeId
        carTagRecordDomainPageQuery.setTypeId(carTagRecordPageQuery.getTagTypeId());
        if (StringUtils.isNotEmpty(carTagRecordPageQuery.getTagName())) {
            CarTagTypeEntity tagTypeByName = carTagTypeGateway.getTagTypeByName(carTagRecordPageQuery.getTagName());
            Integer typeId = Optional.ofNullable(tagTypeByName).map(CarTagTypeEntity::getTypeId).orElse(null);
            carTagRecordDomainPageQuery.setTypeId(typeId);
        }
        PageDTO<CarTagRecordEntity> carTagRecordEntityPageDTO = carTagRecordGateway.page(carTagRecordDomainPageQuery);
        List<CarTagRecordEntity> list = carTagRecordEntityPageDTO.getList();
        if (CollectionUtils.isEmpty(list)) {
            return ConvertorHelper.convert(carTagRecordEntityPageDTO, CarTagRecordCo.class);
        }
        // 从车辆标签类型表中查询标签名称组装数据
        List<Integer> typeIds = list.stream().map(CarTagRecordEntity::getTypeId).collect(Collectors.toList());
        List<CarTagTypeEntity> carTagTypeEntityList = carTagTypeGateway.carTagTypeListByTypeIdsHaveDel(typeIds);
        Map<Integer, CarTagTypeEntity> carTagTypeIdNameMap = carTagTypeEntityList.stream().collect(Collectors.toMap(CarTagTypeEntity::getTypeId, v->v, (v1, v2) -> v1));
        // 组装 标记人姓名 和 手机号字段
        Set<String> opPinList = list.stream().map(CarTagRecordEntity::getCreatedPin).collect(Collectors.toSet());
        Set<String> cancelPinList = list.stream().map(CarTagRecordEntity::getCancelPin).collect(Collectors.toSet());
        opPinList.addAll(cancelPinList);
        List<UserEntity> userListByPin = userGateway.getUserListByPin(opPinList.toArray(new String[]{}));
        Map<String, UserEntity> userPinMap = userListByPin.stream().collect(Collectors.toMap(UserEntity::getPin, v -> v, (v1, v2) -> v1));
        return ConvertorHelper.convert(carTagRecordEntityPageDTO, n -> {
            CarTagRecordCo recordCo = ConvertorHelper.copyProperties(n, CarTagRecordCo.class);
            recordCo.setTypeName(Optional.ofNullable(carTagTypeIdNameMap.get(n.getTypeId())).map(CarTagTypeEntity::getName).orElse(null));
            recordCo.setTypeIzDel(Optional.ofNullable(carTagTypeIdNameMap.get(n.getTypeId())).map(CarTagTypeEntity::getIzDel).orElse(false));
            if ("System".equals(n.getCreatedPin())){
                recordCo.setOpName("系统标记");
            }else {
                recordCo.setOpName(Optional.ofNullable(userPinMap.get(n.getCreatedPin())).map(UserEntity::getName).orElse(null));
            }
            recordCo.setOpPhone(Optional.ofNullable(userPinMap.get(n.getCreatedPin())).map(UserEntity::getPhone).orElse(null));
            if ("System".equals(n.getCancelPin())){
                recordCo.setCancelName("系统取消");
            }else {
                recordCo.setCancelName(Optional.ofNullable(userPinMap.get(n.getCancelPin())).map(UserEntity::getName).orElse(null));
            }
            recordCo.setIzHaveTask(n.izHaveTask());
            return recordCo;
        });
    }

    @Override
    public List<CarTagRecordCo> carTagRecordList(CarTagListQuery carTagListQuery) {
        List<CarTagRecordEntity> carTagRecordEntities = carTagRecordGateway.recordListByCarTypeIds(carTagListQuery.getCarTagIds());
        List<CarTagRecordCo> convert = ConvertorHelper.convert(carTagRecordEntities, CarTagRecordCo.class);
        return convert;
    }

    @Override
    public Integer carTagRecordDel(CarTagRecordDelCmd carTagRecordDelCmd) {
        // 1、查询是否有生成任务的记录
        Boolean izHaveCreateTask = carTagRecordGateway.izHaveCreateTask(carTagRecordDelCmd.getIds());
        if (izHaveCreateTask) {
            throw new BizException(ManagementMsgCode.CAR_RECORD_HAVE_TASK);
        }
        List<CarTagRecordEntity> carTagRecordEntities = carTagRecordGateway.recordListByIds(carTagRecordDelCmd.getIds());
        // 2、删除标签记录
        Integer del = carTagRecordGateway.carTagRecordDel(carTagRecordDelCmd.getIds());
        // 3、发送kafka 给 consume 更新车辆标签状态
        Set<String> collect = carTagRecordEntities.stream().map(n -> n.getCarId()).collect(Collectors.toSet());
        this.carTagKafkaAsync(new ArrayList<>(collect), carTagRecordDelCmd.getServiceId());
        return del;
    }

    @Override
    public CarTagRecordAddCo carTagRecordAdd(CarTagRecordAddCmd carTagRecordAddCmd) {
        List<String> errorCarIds = new ArrayList<>();
        Long serviceId = carTagRecordAddCmd.getServiceId();
        Integer typeId = carTagRecordAddCmd.getTypeId();
        List<String> carIds = carTagRecordAddCmd.getCarIds();

        CarTagTypeEntity carTagTypeEntity = carTagTypeGateway.getByTypeId(typeId);
        Assert.notNull(carTagTypeEntity, ManagementMsgCode.CAR_TAG_TYPE_NOT_EXISTS);
        Assert.isTrue(carTagTypeEntity.getIzEnable(), ManagementMsgCode.CAR_TAG_TYPE_DIS_ENABLE);
        // 服务区
        List<CarInfoEntity> inServiceCar = carInfoGateway.checkCarListInServiceId(carIds, serviceId);
        if (CollectionUtils.isEmpty(inServiceCar)) {
            return createCarTagRecordAddCo(carIds, carIds.size(), carTagRecordAddCmd.getType());
        }
        Map<String, String> inServiceCarMap = inServiceCar.stream().collect(Collectors.toMap(CarInfoEntity::getCarId, CarInfoEntity::getImei, (v1, v2) -> v1));
        Iterator<String> iterator = carIds.iterator();
        while (iterator.hasNext()) {
            String carId = iterator.next();
            if (!inServiceCarMap.containsKey(carId)) {
                errorCarIds.add(carId);
            }
        }
        // 查询已存在该任务的carId列表
        List<String> haveRecordCarList = carTagRecordGateway.haveRecordCarList(serviceId, typeId, carIds);
        // 删除已存在的carId
        for (String carId : haveRecordCarList) {
            inServiceCarMap.remove(carId);
            errorCarIds.add(carId);
        }
        // 新建任务 （DB）
        if (inServiceCarMap.keySet().size() == 0) {
            return createCarTagRecordAddCo(errorCarIds, carIds.size(), carTagRecordAddCmd.getType());
        }
        ArrayList<String> createCarId = new ArrayList<>(inServiceCarMap.keySet());
        ArrayList<String> createImei = new ArrayList<>(inServiceCarMap.values());
        carTagRecordGateway.carTagRecordAdd(serviceId, carTagRecordAddCmd.getMaintainAreaId(), typeId, createCarId, createImei);
        // 发送kafka 给 consume 更新车辆标签状态
        this.carTagKafkaAsync(carIds, serviceId);
        return createCarTagRecordAddCo(errorCarIds, carIds.size(), carTagRecordAddCmd.getType());
    }

    @Override
    public CarTagRecordAddCo carTagRecordAddList(CarTagRecordBatchAddCmd carTagRecordAddCmd) {
        List<String> errorCarIds = new ArrayList<>();

        Long serviceId = carTagRecordAddCmd.getServiceId();
        List<Integer> typeIds = carTagRecordAddCmd.getTypeId();
        List<String> carIds = carTagRecordAddCmd.getCarIds();
        // 服务区
        typeIds = carTagTypeGateway.checkEnableTags(typeIds);
        Assert.notEmpty(typeIds, ManagementMsgCode.CAR_TAG_TYPE_DIS_ENABLE_LIST);
        List<CarInfoEntity> inServiceCar = carInfoGateway.checkCarListInServiceId(carIds, serviceId);
        if (CollectionUtils.isEmpty(inServiceCar)) {
            return createCarTagRecordAddCo(carIds, carIds.size(), carTagRecordAddCmd.getType());
        }
        Map<String, String> inServiceCarMap = inServiceCar.stream().collect(Collectors.toMap(CarInfoEntity::getCarId, CarInfoEntity::getImei, (v1, v2) -> v1));
        ArrayList<String> createCarId = new ArrayList<>(inServiceCarMap.keySet());
        ArrayList<String> createImei = new ArrayList<>(inServiceCarMap.values());

        Iterator<String> iterator = carIds.iterator();
        while (iterator.hasNext()) {
            String carId = iterator.next();
            if (!inServiceCarMap.containsKey(carId)) {
                errorCarIds.add(carId);
            }
        }
        // 查询已经打标的车辆列表
        List<HasRecordEntity> hasRecordEntities = carTagRecordGateway.haveRecordCarListByTypes(serviceId, typeIds, createCarId);
        log.info("hasRecordEntities={}", JSON.toJSONString(hasRecordEntities));
        //构建需要打标的车辆列表
        List<HasRecordEntity> needRecordEntities = new ArrayList<>();
        for (Integer typeId : typeIds) {
            HasRecordEntity needRecordEntity = new HasRecordEntity(typeId, createCarId, createImei);
            if (!CollectionUtils.isEmpty(hasRecordEntities)) {
                for (HasRecordEntity hasRecordEntity : hasRecordEntities) {
                    if (typeId.equals(hasRecordEntity.getTypeId())) {
                        HashMap<String, String> map = new HashMap<>(inServiceCarMap);
                        for (String carId : hasRecordEntity.getCarIds()) {
                            map.remove(carId);
                        }
                        ArrayList<String> needCarId = new ArrayList<>(map.keySet());
                        ArrayList<String> needImei = new ArrayList<>(map.values());
                        needRecordEntity.setCarIds(needCarId);
                        needRecordEntity.setImeis(needImei);
                    }
                }
            }
            if (needRecordEntity.getCarIds().size() > 0) {
                needRecordEntities.add(needRecordEntity);
            }
        }
        log.info("needRecordEntities={}", JSON.toJSONString(needRecordEntities));
        if (!CollectionUtils.isEmpty(needRecordEntities)) {
            for (HasRecordEntity needRecordEntity : needRecordEntities) {
                carTagRecordGateway.carTagRecordAdd(serviceId, carTagRecordAddCmd.getMaintainAreaId(), needRecordEntity.getTypeId(), needRecordEntity.getCarIds(), needRecordEntity.getImeis());
            }
        } else {
            return createCarTagRecordAddCo(carIds, carIds.size(), carTagRecordAddCmd.getType());
        }
        // 发送kafka 给 consume 更新车辆标签状态
        this.carTagKafkaAsync(createCarId, serviceId);
        return createCarTagRecordAddCo(errorCarIds, carIds.size(), carTagRecordAddCmd.getType());
    }

    @Override
    public CarTagRecordAddCo carTagRecordRemoveList(CarTagRecordBatchRemoveCmd cmd) {
        log.info("cmd={}", JSON.toJSONString(cmd));
        List<String> errorCarIds = new ArrayList<>();
        //需要打标签的车辆
        List<String> tagCars = new ArrayList<>(cmd.getCarIds());
        if (cmd.getHasAll()) {
            //同时有标签的车辆
            List<HasAllTypeRecordEntity> hasAllTagRecord = carTagRecordGateway.getHasAllTagRecord(cmd.getServiceId(), cmd.getTypeId(), cmd.getCarIds());
            log.info("hasAllTagRecord={}", JSON.toJSONString(hasAllTagRecord));
            if (CollectionUtils.isEmpty(hasAllTagRecord)) {
                errorCarIds.addAll(cmd.getCarIds());
                return createCarTagRecordAddCo(errorCarIds, 0, cmd.getType());
            } else {
                errorCarIds.addAll(cmd.getCarIds());
                List<String> collect = hasAllTagRecord.stream().map(item -> item.getCarId()).collect(Collectors.toList());
                errorCarIds.removeAll(collect);
                tagCars = new ArrayList<>(collect);
            }
        }
        Integer integer = carTagRecordGateway.carTagRecordDelBatch(cmd.getServiceId(), cmd.getTypeId(), tagCars);
        if (integer.equals(0)) {
            return createCarTagRecordAddCo(tagCars, cmd.getCarIds().size(), cmd.getType());
        }
        this.carTagKafkaAsync(tagCars, cmd.getServiceId());
        return createCarTagRecordAddCo(errorCarIds, cmd.getCarIds().size(), cmd.getType());
    }

    @Override
    public Integer carTagTaskClose(CarTagTaskCloseCmd carTagTaskCloseCmd) {
        // 根据taskId查询标签
        CarTagRecordEntity recordEntity = carTagRecordGateway.getByTaskId(carTagTaskCloseCmd.getTaskId(), carTagTaskCloseCmd.getType());
        recordEntity.closeTask(carTagTaskCloseCmd.getType());
        Integer integer = carTagRecordGateway.updateCarTag(recordEntity);
        if (recordEntity.getIzCancel()) {
            ArrayList<String> carIdList = new ArrayList<>();
            carIdList.add(recordEntity.getCarId());
            this.carTagKafkaAsync(carIdList, recordEntity.getServiceId());
        }
        return integer;
    }

    @Override
    public void carTagRecordAddCarIdTypeIdsAsync(CarTagRecordAddCarIdTypeIdsCmd carTagRecordAddCmd) {
        Long serviceId = carTagRecordAddCmd.getServiceId();
        List<Integer> typeIds = carTagRecordAddCmd.getTypeIds();
        String carId = carTagRecordAddCmd.getCarId();
        typeIds = carTagTypeGateway.checkEnableTags(typeIds);
        Assert.notEmpty(typeIds);
        // 服务区
        CarInfoEntity carById = carInfoGateway.getCarById(carId);
        Assert.notNull(carById);
        Assert.isTrue(serviceId.equals(carById.getServiceId()), ManagementMsgCode.CAR_NOT_IN_SERVICE);

        // 过滤车辆已使用的typeId
        List<CarTagRecordEntity> carTagRecordEntities = carTagRecordGateway.getByCarId(serviceId, carId);
        if (!CollectionUtils.isEmpty(carTagRecordEntities)) {
            List<Integer> haveTypeIds = carTagRecordEntities.stream().map(CarTagRecordEntity::getTypeId).collect(Collectors.toList());
            typeIds = typeIds.stream().filter(n -> !haveTypeIds.contains(n)).collect(Collectors.toList());
            Assert.notEmpty(typeIds);
        }

        carTagRecordGateway.carTagRecordAddOneCar(serviceId, carTagRecordAddCmd.getMaintainAreaId(), typeIds, carId, carById.getImei());
        // 发送kafka 给 consume 更新车辆标签状态
        this.carTagKafkaAsync(Collections.singletonList(carId), serviceId);
    }

    @Override
    public void carTagRecordRemoveCarIdTypeIdsAsync(CarTagRecordAddCarIdTypeIdsCmd carTagRecordAddCmd) {
        // 获取能删除的typeId
        carTagRecordGateway.carTagRecordDelBatch(carTagRecordAddCmd.getServiceId(), carTagRecordAddCmd.getTypeIds(), Collections.singletonList(carTagRecordAddCmd.getCarId()));
        this.carTagKafkaAsync(Collections.singletonList(carTagRecordAddCmd.getCarId()), carTagRecordAddCmd.getServiceId());
    }

    private void carTagKafkaAsync(List<String> carIds, Long serviceId) {
        // 查询车辆的所有标签
        // 分批查询，避免慢sql
        List<List<String>> partition = Lists.partition(carIds, 50);
        for (List<String> partitionCarIds : partition) {
            List<CarTagRecordEntity> carTagRecordList = carTagRecordGateway.recordListByCarIds(partitionCarIds);
            carTagRecordGateway.carTagKafkaAsync(partitionCarIds, carTagRecordList, serviceId);
        }
    }

    private CarTagRecordAddCo createCarTagRecordAddCo(List<String> errorCarList, Integer count, Integer type) {
        CarTagRecordAddCo carTagRecordAddCo = new CarTagRecordAddCo(errorCarList, count);
        if ((type == 0 || type == 2) && !CollectionUtils.isEmpty(errorCarList)) {
            Long billId = createRecordErrorCarUrl(errorCarList);
            carTagRecordAddCo.setBillId(billId);
        }
        return carTagRecordAddCo;
    }

    private Long createRecordErrorCarUrl(List<String> errorCarList) {
        Long billId = 0L;
        String title = "车辆标记失败车辆";
        ExportParams params = new ExportParams();
        String filename = title + DateUtils.getNow() + ".xlsx";
        List<CarTagRecordErrorCarIdListExcelCo> collect = errorCarList.stream().map(CarTagRecordErrorCarIdListExcelCo::new).collect(Collectors.toList());
        try (Workbook sheets = ExcelExportUtil.exportExcel(params, CarTagRecordErrorCarIdListExcelCo.class, collect)) {
            FileEntity fileEntity = new FileEntity();
            fileEntity.setName(filename);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            sheets.write(bos);
            InputStream inputStream = new ByteArrayInputStream(bos.toByteArray());
            fileEntity.setInputStream(inputStream);
            billId = fileGateway.uploadAsync(fileEntity);
        } catch (Exception e) {
            log.error("file export upload error {}", e.getMessage());
        }
        return billId;
    }

}
