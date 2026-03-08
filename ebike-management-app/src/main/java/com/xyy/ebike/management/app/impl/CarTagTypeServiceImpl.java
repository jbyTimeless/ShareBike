package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.Assert;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.CarTagTypeCo;
import com.xyy.ebike.management.api.dto.CarTagBatchCmd;
import com.xyy.ebike.management.api.dto.CarTagTypeCmd;
import com.xyy.ebike.management.api.query.CarTagTypePageQry;
import com.xyy.ebike.management.api.query.CarTagTypeQuery;
import com.xyy.ebike.management.app.CarTagTypeService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.domain.entity.CarTagTypeEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.gateway.CarTagRecordGateway;
import com.xyy.ebike.management.domain.gateway.CarTagTypeGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.exception.BizException;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/4/18 13:39
 */
@Service
public class CarTagTypeServiceImpl implements CarTagTypeService {

    @Resource
    private CarTagTypeGateway carTagTypeGateway;

    @Resource
    private CarTagRecordGateway carTagRecordGateway;

    @Resource
    private UserGateway userGateway;

    @Override
    public List<CarTagTypeCo> carTagTypeList(CarTagTypeQuery carTagTypeQuery) {
        List<CarTagTypeEntity> carTagTypeEntityList = carTagTypeGateway.carTagTypeList(carTagTypeQuery.getTypeIds(),carTagTypeQuery.getIzEnable());
        return ConvertorHelper.convert(carTagTypeEntityList,CarTagTypeCo.class);
    }

    @Override
    public List<CarTagTypeCo> allCarTagType(){
        List<CarTagTypeEntity> carTagTypeEntityList = carTagTypeGateway.allCarTagType();
        return ConvertorHelper.convert(carTagTypeEntityList,CarTagTypeCo.class);
    }

    @Override
    public void batchEnable(CarTagBatchCmd carTagBatchEnableCmd) {
        carTagTypeGateway.batchEnable(carTagBatchEnableCmd.getTypeIds(),carTagBatchEnableCmd.getIzEnable());
    }


    @Override
    public void carTagTypeAdd(CarTagTypeCmd carTagTypeAddCmd) {
        String tagName = carTagTypeAddCmd.getTagName();
        // 1、判断标签是否已存在
        CarTagTypeEntity carTagTypeEntity = carTagTypeGateway.getTagTypeByName(tagName);
        if (carTagTypeEntity != null){
            throw new BizException(ManagementMsgCode.CAR_TAG_EXIST);
        }
        // 2、个数校验
//        Long count = carTagTypeGateway.serviceCarTagTypeCount();
//        if (count >= 20){
//            throw new BizException(ManagementMsgCode.CAR_TAG_NUM_EXCEED);
//        }
        carTagTypeGateway.addCarTagType(tagName,carTagTypeAddCmd.getIzEnable());
    }


//    @Override
//    public void carTagTypeSort(CarTagTypeSortCmd carTagTypeSortCmd) {
//        List<Integer> idSort = carTagTypeSortCmd.getIdSort();
//        List<CarTagTypeEntity> carTagTypeEntityList = new ArrayList<>();
//        for (int i = 0; i < idSort.size(); i++) {
//            CarTagTypeEntity carTagTypeEntity = new CarTagTypeEntity();
//            carTagTypeEntity.setId(idSort.get(i));
//            carTagTypeEntity.setSort(idSort.size()-i);
//            carTagTypeEntityList.add(carTagTypeEntity);
//        }
//        carTagTypeGateway.carTagTypeSort(carTagTypeEntityList);
//    }

    @Override
    public void carTagTypeDelete(CarTagTypeCmd carTagTypeCmd) {
        CarTagTypeEntity byTypeId = carTagTypeGateway.getByTypeId(carTagTypeCmd.getTypeId());
        Assert.isTrue(!byTypeId.getIzEnable(),ManagementMsgCode.CAR_TAG_TYPE_DIS_ENABLE_DEL);
        Boolean izHaveRecord = carTagRecordGateway.izHaveRecord(carTagTypeCmd.getTypeId());
        Assert.isTrue(!izHaveRecord,ManagementMsgCode.CAR_TAG_TYPE_NOT_DEL_RECORD_HAVE);
        carTagTypeGateway.deleteByTypeId(carTagTypeCmd.getTypeId());
    }

    @Override
    public Integer carTagTypeDeleteBatch(CarTagBatchCmd cmd) {
        List<Integer> enableTypeIds = carTagTypeGateway.checkEnableTags(cmd.getTypeIds());
        Assert.isTrue(CollectionUtils.isEmpty(enableTypeIds),ManagementMsgCode.CAR_TAG_TYPE_DIS_ENABLE_DEL);
        List<Integer> delTypeIds = cmd.getTypeIds().stream().filter(n -> !carTagRecordGateway.izHaveRecord(n)).collect(Collectors.toList());
        Assert.notEmpty(delTypeIds,ManagementMsgCode.CAR_TAG_TYPE_NOT_DEL_RECORD_HAVE);
        return carTagTypeGateway.deleteByTypeIdBatch(delTypeIds);
    }

    @Override
    public void update(CarTagTypeCmd cmd) {
        CarTagTypeEntity carTagTypeEntity = ConvertorHelper.copyProperties(cmd, CarTagTypeEntity.class);
        carTagTypeEntity.setName(cmd.getTagName());
        carTagTypeGateway.update(carTagTypeEntity);
    }

    @Override
    public PageDTO<CarTagTypeCo> carTagTypePage(CarTagTypePageQry pageQuery) {
        PageDTO<CarTagTypeEntity> page =carTagTypeGateway.carTagTypePage(pageQuery.getPageNum(),pageQuery.getPageSize());
        if (page.getPageSize() == 0 || CollectionUtils.isEmpty(page.getList())){
            return ConvertorHelper.convert(page,CarTagTypeCo.class);
        }
        List<String> pinList = page.getList().stream().map(CarTagTypeEntity::getUpdatedPin).collect(Collectors.toList());
        List<UserEntity> userListByPin = userGateway.getUserListByPin(pinList.toArray(new String[]{}));
        Map<String, UserEntity> userPinMap = userListByPin.stream().collect(Collectors.toMap(UserEntity::getPin, v -> v, (v1, v2) -> v1));
        return ConvertorHelper.convert(page,n -> {
            CarTagTypeCo carTagTypeCo = ConvertorHelper.copyProperties(n, CarTagTypeCo.class);
            carTagTypeCo.setUpdatedName(Optional.ofNullable(userPinMap.get(n.getUpdatedPin())).map(UserEntity::getName).orElse(null));
            return carTagTypeCo;
        });
    }

}
