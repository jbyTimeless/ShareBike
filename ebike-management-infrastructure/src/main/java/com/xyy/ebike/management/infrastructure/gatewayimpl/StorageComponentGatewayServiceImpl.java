package com.xyy.ebike.management.infrastructure.gatewayimpl;


import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.JsonUtils;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.fence.api.FenceRfidApi;
import com.xyy.ebike.fence.api.dto.rfid.FenceInfoByRfidsCO;
import com.xyy.ebike.fence.api.dto.rfid.FenceInfoByRfidsCmd;
import com.xyy.ebike.fence.api.dto.rfid.FenceRfidChangeCmd;
import com.xyy.ebike.fence.api.dto.rfid.FenceRfidSaveCmd;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.domain.entity.StorageBatteryEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentAppEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentNoEntity;
import com.xyy.ebike.management.domain.gateway.StorageComponentGateway;
import com.xyy.ebike.management.infrastructure.convertor.PageConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageComponentDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StorageComponentMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StorageRecordMapper;
import com.xyy.exception.BizException;
import com.xyy.exception.MsgCode;
import com.xyy.redis.RedisMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Description 配件信息gateway
 * @Author 余孛
 * @Date 2022/5/6 11:53
 */
@Service
public class StorageComponentGatewayServiceImpl implements StorageComponentGateway {

    @Autowired
    private StorageComponentMapper storageComponentMapper;

    @Autowired
    private StorageRecordMapper storageRecordMapper;

    @Resource
    private RedisMapper redisMapper;

    @Autowired
    private FenceRfidApi fenceRfidApi;


    @Override
    public Map<String,String> queryFendInfoByRfids(List<String> rfids){
        if(CollectionUtils.isEmpty(rfids)) return null;
        FenceInfoByRfidsCmd fenceInfoByRfidsCmd = CommandContextHolder.genParam(FenceInfoByRfidsCmd.class);
        fenceInfoByRfidsCmd.setRfidCodes(rfids);
        List<FenceInfoByRfidsCO> fenceInfos = fenceRfidApi.queryFenceByRfids(fenceInfoByRfidsCmd);
        if(CollectionUtils.isEmpty(fenceInfos)) return null;
        return fenceInfos.stream().collect(Collectors.toMap(FenceInfoByRfidsCO::getRfidCode,FenceInfoByRfidsCO::getFenceInfo, (k1, k2) -> k1));
    }

    @Override
    public Integer saveOrUpdateFenceRfid(Long fenceNo, String rfidNo) {
        FenceRfidSaveCmd cmd=new FenceRfidSaveCmd();
        CommandContextHolder.genContext(cmd);
        cmd.setFenceId(fenceNo);
        cmd.setRfidCode(rfidNo);
        return fenceRfidApi.saveOrUpdate(cmd);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer batchInset(List<StorageComponentEntity> list) {
        List<StorageComponentDO> storageComponentDOList = ConvertorHelper.convert(list, StorageComponentDO.class);
        return storageComponentMapper.insertBatchSomeColumn(storageComponentDOList);
    }

    @Override
    public List<StorageComponentEntity> selectByComponentNo(String componentNo) {
        LambdaQueryWrapper<StorageComponentDO> wrapper = new LambdaQueryWrapper<StorageComponentDO>().eq(StorageComponentDO::getComponentNo, componentNo).eq(StorageComponentDO::getIzDel, false);
        List<StorageComponentDO> list = storageComponentMapper.selectList(wrapper);
        return ConvertorHelper.convert(list, StorageComponentEntity.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer insert(StorageComponentEntity entity) {
        StorageComponentDO storageComponentDO = ConvertorHelper.copyProperties(entity, StorageComponentDO.class);
        return storageComponentMapper.insert(storageComponentDO);
    }

    @Override
    public StorageComponentAppEntity queryByComponentNo(StorageComponentNoEntity entity) {
        StorageComponentAppEntity componentAppEntity = storageComponentMapper.selectByComponentNo(entity);
        if (null == componentAppEntity || StringUtils.isBlank(componentAppEntity.getComponentName())) {
            throw new BizException(ManagementMsgCode.COMPONENT_NOT_EXISTS);
        }
        String receiver = storageRecordMapper.queryReceiverByComponentNo(entity);
        componentAppEntity.setReceiver(receiver);
        return componentAppEntity;
    }

    @Override
    public PageDTO<StorageComponentEntity> pageList(Integer pageNum, Integer pageSize, StorageComponentEntity entity, LocalDateTime warehousingTimeStart, LocalDateTime warehousingTimeEnd) {
        //根据配件配置id查询配件
        List<Long> ids = storageComponentMapper.selectByComponentName(entity.getComponentName());
        LambdaQueryWrapper<StorageComponentDO> wrapper = new LambdaQueryWrapper<>();
        if (CollectionUtils.isEmpty(ids)) {
            return new PageDTO<>();
        }
        wrapper.in(StorageComponentDO::getId, ids);
        if (StringUtils.isNotBlank(entity.getComponentNo())) {
            wrapper.eq(StorageComponentDO::getComponentNo, entity.getComponentNo());
        }
        if (StringUtils.isNotBlank(entity.getBatchNo())) {
            wrapper.eq(StorageComponentDO::getBatchNo, entity.getBatchNo());
        }
        if (null != entity.getStockState()) {
            wrapper.eq(StorageComponentDO::getStockState, entity.getStockState());
        }
        if (null != warehousingTimeStart) {
            wrapper.gt(StorageComponentDO::getWarehousingTime, warehousingTimeStart);
        }
        if (null != warehousingTimeEnd) {
            wrapper.lt(StorageComponentDO::getWarehousingTime, warehousingTimeEnd);
        }
        PageDTO<StorageComponentEntity> pageDTO = PageConvertorHelper.convert(storageComponentMapper.selectPage(new Page<>(pageNum, pageSize), wrapper), StorageComponentEntity.class);
        return pageDTO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer edit(StorageComponentEntity entity) {
        StorageComponentDO storageComponentDO = ConvertorHelper.copyProperties(entity, StorageComponentDO.class);
        LambdaQueryWrapper<StorageComponentDO> wrapper = new LambdaQueryWrapper<StorageComponentDO>().eq(StorageComponentDO::getComponentNo, storageComponentDO.getComponentNo()).eq(StorageComponentDO::getIzDel, false);
        List<StorageComponentDO> list = storageComponentMapper.selectList(wrapper);
        String oldComponentNo = entity.getOldComponentNo();
        if (!CollectionUtils.isEmpty(list)) {
            MsgCode msgCode=ManagementMsgCode.COMPONENT_EXISTS;
            if(StringUtils.isNotEmpty(oldComponentNo)){
                msgCode=ManagementMsgCode.COMPONENT_RFID_EXISTS;
            }
            throw new BizException(msgCode);
        }

        //更新rfid绑定
        if(StringUtils.isNotEmpty(oldComponentNo)){
            FenceRfidChangeCmd cmd = CommandContextHolder.genParam(FenceRfidChangeCmd.class);
            cmd.setOldRfidCode(oldComponentNo);
            cmd.setNewRfidCode(entity.getComponentNo());
            fenceRfidApi.change(cmd);
        }
        redisMapper.delete(ManagementRedisKey.SN_BATTERY_INFO.format(CommandContextHolder.getTenantId(), entity.getComponentNo()));
        return storageComponentMapper.updateById(storageComponentDO);
    }

    @Override
    public List<StorageComponentEntity> selectByComponentNoList(List<String> componentNoList) {
        return storageComponentMapper.selectByComponentNoList(componentNoList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchUpdate(List<StorageComponentEntity> storageComponentEntityList) {
        List<StorageComponentDO> storageComponentDOList = ConvertorHelper.convert(storageComponentEntityList, StorageComponentDO.class);
        storageComponentMapper.updateBatch(storageComponentDOList);

    }

    @Override
    public StorageBatteryEntity info(String batterySn) {
        if (StringUtils.isEmpty(batterySn)) {
            return null;
        }
        String tenantId = CommandContextHolder.getTenantId();
        String key = ManagementRedisKey.SN_BATTERY_INFO.format(tenantId, batterySn);
        StorageBatteryEntity storageBatteryEntity = JSONObject.parseObject(redisMapper.get(key), StorageBatteryEntity.class);
        if (storageBatteryEntity == null) {
            StorageBatteryEntity info = storageComponentMapper.info(batterySn);
            if (info != null) {
                redisMapper.set(key, JsonUtils.toJson(info));
                return info;
            }
            return null;
        } else {
            return storageBatteryEntity;
        }
    }
}
