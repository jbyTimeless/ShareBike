package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.Assert;
import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.fence.api.FenceBusinessApi;
import com.xyy.ebike.fence.api.dto.packing.FenceCO;
import com.xyy.ebike.fence.api.dto.packing.FenceCmd;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.constant.ManagementRedisKey;
import com.xyy.ebike.management.common.enums.BoolEnum;
import com.xyy.ebike.management.common.enums.ComponentClassifyEnum;
import com.xyy.ebike.management.common.enums.ExistCodeEnum;
import com.xyy.ebike.management.common.manager.AsyncManager;
import com.xyy.ebike.management.domain.entity.StorageComponentConfigurationEntity;
import com.xyy.ebike.management.domain.entity.StorageComponentEntity;
import com.xyy.ebike.management.domain.factory.AsyncFactory;
import com.xyy.ebike.management.domain.gateway.StorageComponentConfigurationGateway;
import com.xyy.ebike.management.infrastructure.convertor.PageConvertorHelper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageBatchDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageComponentConfigurationDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StorageComponentDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StorageBatchMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StorageComponentConfigurationMapper;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StorageComponentMapper;
import com.xyy.exception.BizException;
import com.xyy.redis.RedisMapper;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description 配件配置信息Gateway实现
 * @Author 余孛
 * @Date 2022/5/5 11:01
 */
@Service
public class StorageComponentConfigurationGatewayImpl implements StorageComponentConfigurationGateway {

    @Autowired
    private StorageComponentConfigurationMapper storageComponentConfigurationMapper;

    @Autowired
    private StorageBatchMapper storageBatchMapper;

    @Resource
    private StorageComponentMapper storageComponentMapper;

    @Resource
    private RedisMapper redisMapper;


    @Autowired
    private FenceBusinessApi fenceBusinessApi;


    @Override
    public Boolean checkFenceId(Long fenceId) {
        Assert.notNull(fenceId,ManagementMsgCode.FENCE_ID_NOT_NULL);
        FenceCmd fenceCmd=new FenceCmd();
        CommandContextHolder.genContext(fenceCmd);
        fenceCmd.setId(fenceId);
        FenceCO fenceCO = fenceBusinessApi.queryByFenceId(fenceCmd);
        if(fenceCO!=null && fenceCO.getId()!=null){return true;}
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer save(StorageComponentConfigurationEntity storageComponentConfigurationEntity) {
        Integer componentClassify = storageComponentConfigurationEntity.getComponentClassify();

        Assert.notNull(ComponentClassifyEnum.getMsg(componentClassify),ManagementMsgCode.COMPONENT_CLASSIFY_NOT_EXISTS);
        Integer rfidCodeEnum = ComponentClassifyEnum.RFID.getCode();
        if(rfidCodeEnum.equals(componentClassify)){
            storageComponentConfigurationEntity.setAbandonMaximum(0);
            storageComponentConfigurationEntity.setRepairMaximum(0);
            storageComponentConfigurationEntity.setExistCode(ExistCodeEnum.EXISTS.getCode());
            storageComponentConfigurationEntity.setIzBms(BoolEnum.FALSE.getCode());
        }

        if (ExistCodeEnum.EXISTS.getCode().equals(storageComponentConfigurationEntity.getExistCode())
       && !rfidCodeEnum.equals(componentClassify)) {
            if (null == storageComponentConfigurationEntity.getAbandonMaximum()
                    || storageComponentConfigurationEntity.getAbandonMaximum().compareTo(0) < 0
                    || null == storageComponentConfigurationEntity.getRepairMaximum()
                    || storageComponentConfigurationEntity.getRepairMaximum().compareTo(0) < 0) {
                throw new BizException(ManagementMsgCode.NUM_CANNOT_BELOW_ZERO);
            }
        }
        StorageComponentConfigurationDO storageComponentConfigurationDO = ConvertorHelper.copyProperties(storageComponentConfigurationEntity, StorageComponentConfigurationDO.class);
        if (null == storageComponentConfigurationDO.getId()) {
            //对于已经有的数据,不添加
            LambdaQueryWrapper<StorageComponentConfigurationDO> wrapper = new LambdaQueryWrapper<StorageComponentConfigurationDO>();
            if (StringUtils.isNotBlank(storageComponentConfigurationDO.getComponentName())) {
                wrapper.eq(StorageComponentConfigurationDO::getComponentName, storageComponentConfigurationDO.getComponentName());
            }
            StorageComponentConfigurationDO dbDo = storageComponentConfigurationMapper.selectOne(wrapper);
            if (null != dbDo) {
                throw new BizException(ManagementMsgCode.COMPONENT_NAME_EXISTS);
            }
            storageComponentConfigurationMapper.insert(storageComponentConfigurationDO);
        } else {
            StorageComponentConfigurationDO dbDto = storageComponentConfigurationMapper.selectById(storageComponentConfigurationDO.getId());
            //有无编码字段不能修改
            if (null != dbDto && null != dbDto.getExistCode() && null != storageComponentConfigurationEntity.getExistCode() && !dbDto.getExistCode().equals(storageComponentConfigurationEntity.getExistCode())) {
                throw new BizException(ManagementMsgCode.CODE_CANNOT_EDIT);
            }
            //配件名称不能修改为已有的配件名称
            LambdaQueryWrapper<StorageComponentConfigurationDO> wrapper = new LambdaQueryWrapper<>();
            List<StorageComponentConfigurationDO> list = storageComponentConfigurationMapper.selectList(wrapper);
            List<String> dbComponentNameList = list.stream().map(StorageComponentConfigurationDO::getComponentName).distinct().collect(Collectors.toList());
            //1、去除掉本身的配件名称
            String componentName = "";
            if (null != dbDto) {
                componentName = dbDto.getComponentName();
            }
            if (StringUtils.isNotBlank(componentName)) {
                dbComponentNameList.remove(componentName);
            }
            if (!CollectionUtils.isEmpty(dbComponentNameList) && dbComponentNameList.contains(storageComponentConfigurationEntity.getComponentName())) {
                throw new BizException(ManagementMsgCode.COMPONENT_NAME_EXISTS);
            }
            storageComponentConfigurationMapper.updateById(storageComponentConfigurationDO);
        }
        // 清除电池的缓存
        List<StorageComponentEntity> storageComponentList = ConvertorHelper.convert(
                storageComponentMapper.selectList(new LambdaQueryWrapper<StorageComponentDO>().eq(StorageComponentDO::getConfigId, storageComponentConfigurationEntity.getId())), StorageComponentEntity.class
        );
        if (storageComponentList != null) {
            AsyncManager.me().execute(AsyncFactory.deleteStorageComponentCache(storageComponentList, CommandContextHolder.getCommandContext()));
        }
        return 1;
    }

    @Override
    public void deleteStorageComponentCache(List<StorageComponentEntity> storageComponentList) {
        storageComponentList.forEach(info -> {
            redisMapper.delete(ManagementRedisKey.SN_BATTERY_INFO.format(CommandContextHolder.getTenantId(), info.getComponentNo()));
        });
    }

    @Override
    public PageDTO<StorageComponentConfigurationEntity> pageList(Integer pageNum, Integer pageSize, StorageComponentConfigurationEntity entity) {
        LambdaQueryWrapper<StorageComponentConfigurationDO> wrapper = new LambdaQueryWrapper<StorageComponentConfigurationDO>();
        if (null != entity && StringUtils.isNotBlank(entity.getComponentName())) {
            wrapper.eq(StorageComponentConfigurationDO::getComponentName, entity.getComponentName());
        }
        if (null != entity && StringUtils.isNotBlank(entity.getBrand())) {
            wrapper.eq(StorageComponentConfigurationDO::getBrand, entity.getBrand());
        }
        if (null != entity && null != entity.getIsEnable()) {
            wrapper.eq(StorageComponentConfigurationDO::getIsEnable, entity.getIsEnable());
        }
        PageDTO<StorageComponentConfigurationEntity> pageDTO = PageConvertorHelper.convert(storageComponentConfigurationMapper.selectPage(new Page<>(pageNum, pageSize), wrapper), StorageComponentConfigurationEntity.class);
        return pageDTO;
    }

    @Override
    public void delete(Long id) {
        StorageComponentConfigurationDO storageComponentConfigurationDO = storageComponentConfigurationMapper.selectOne(new LambdaQueryWrapper<StorageComponentConfigurationDO>().eq(StorageComponentConfigurationDO::getId, id));
        if (null != storageComponentConfigurationDO) {
            Long storageComponentId = storageComponentConfigurationDO.getId();
            List<StorageBatchDO> list = storageBatchMapper.selectList(new LambdaQueryWrapper<StorageBatchDO>().eq(StorageBatchDO::getStorageComponentId, storageComponentId).eq(StorageBatchDO::getIzDel, false));
            if (!CollectionUtils.isEmpty(list)) {
                throw new BizException(ManagementMsgCode.COMPONENT_CANNOT_DELETE);
            }
        }
        StorageComponentConfigurationDO delDO = new StorageComponentConfigurationDO();
        delDO.setIzDel(true);
        storageComponentConfigurationMapper.logicDeleteByWrapper(delDO, new LambdaQueryWrapper<StorageComponentConfigurationDO>().eq(StorageComponentConfigurationDO::getId, id));
    }

    @Override
    public List<String> queryAllComponentNameList(StorageComponentConfigurationEntity entity) {
        LambdaQueryWrapper<StorageComponentConfigurationDO> wrapper = new LambdaQueryWrapper<>();
        if (null != entity.getExistCode()) {
            wrapper.eq(StorageComponentConfigurationDO::getExistCode, entity.getExistCode());
        }
        if (null != entity.getIsEnable()) {
            wrapper.eq(StorageComponentConfigurationDO::getIsEnable, entity.getIsEnable());
        }
        List<StorageComponentConfigurationDO> list = storageComponentConfigurationMapper.selectList(wrapper);
        if (CollectionUtils.isEmpty(list)) {
            return Lists.newArrayList();
        }
        return list.stream().map(StorageComponentConfigurationDO::getComponentName).collect(Collectors.toList());
    }

    @Override
    public List<StorageComponentConfigurationEntity> queryAllComponentNameMapList(StorageComponentConfigurationEntity entity) {
        LambdaQueryWrapper<StorageComponentConfigurationDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(StorageComponentConfigurationDO::getId,StorageComponentConfigurationDO::getComponentName,
                StorageComponentConfigurationDO::getComponentClassify);
        if (null != entity.getExistCode()) {
            wrapper.eq(StorageComponentConfigurationDO::getExistCode, entity.getExistCode());
        }
        if (null != entity.getIsEnable()) {
            wrapper.eq(StorageComponentConfigurationDO::getIsEnable, entity.getIsEnable());
        }
        List<StorageComponentConfigurationDO> list = storageComponentConfigurationMapper.selectList(wrapper);
        if (CollectionUtils.isEmpty(list)) {
            return Lists.newArrayList();
        }
        return ConvertorHelper.convert(list, StorageComponentConfigurationEntity.class);
    }




    @Override
    public StorageComponentConfigurationEntity queryByComponentName(String componentName) {
        LambdaQueryWrapper<StorageComponentConfigurationDO> wrapper = new LambdaQueryWrapper<StorageComponentConfigurationDO>()
                .eq(StorageComponentConfigurationDO::getComponentName, componentName);
        return ConvertorHelper.copyProperties(storageComponentConfigurationMapper.selectOne(wrapper), StorageComponentConfigurationEntity.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(StorageComponentConfigurationEntity entity) {
        StorageComponentConfigurationDO storageComponentConfigurationDO = ConvertorHelper.copyProperties(entity, StorageComponentConfigurationDO.class);
        storageComponentConfigurationMapper.updateById(storageComponentConfigurationDO);
    }

    @Override
    public List<StorageComponentConfigurationEntity> queryByComponentNameList(List<String> componentNameList) {
        LambdaQueryWrapper<StorageComponentConfigurationDO> wrapper = new LambdaQueryWrapper<StorageComponentConfigurationDO>()
                .in(StorageComponentConfigurationDO::getComponentName, componentNameList);
        return ConvertorHelper.convert(storageComponentConfigurationMapper.selectList(wrapper), StorageComponentConfigurationEntity.class);
    }

    @Override
    public List<String> queryBrandList() {
        LambdaQueryWrapper<StorageComponentConfigurationDO> wrapper = new LambdaQueryWrapper<StorageComponentConfigurationDO>().eq(StorageComponentConfigurationDO::getIzDel, false);
        List<StorageComponentConfigurationDO> list = storageComponentConfigurationMapper.selectList(wrapper);
        if (CollectionUtils.isEmpty(list)) {
            return Lists.newArrayList();
        }
        return list.stream().map(StorageComponentConfigurationDO::getBrand).distinct().collect(Collectors.toList());
    }

    @Override
    public StorageComponentConfigurationEntity queryById(Long storageComponentId) {
        return ConvertorHelper.copyProperties(storageComponentConfigurationMapper.selectById(storageComponentId), StorageComponentConfigurationEntity.class);
    }

    @Override
    public List<StorageComponentConfigurationEntity> queryByIdList(List<Long> storageComponentIdList) {
        LambdaQueryWrapper<StorageComponentConfigurationDO> wrapper = new LambdaQueryWrapper<StorageComponentConfigurationDO>()
                .eq(StorageComponentConfigurationDO::getIzDel, false)
                .in(StorageComponentConfigurationDO::getId, storageComponentIdList);
        List<StorageComponentConfigurationDO> list = storageComponentConfigurationMapper.selectList(wrapper);
        return ConvertorHelper.convert(list, StorageComponentConfigurationEntity.class);
    }


}
