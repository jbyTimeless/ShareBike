package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.LogItemEntity;
import com.xyy.ebike.management.domain.entity.OperationLogEntity;
import com.xyy.ebike.management.domain.entity.SlsLogQueryEntity;
import com.xyy.ebike.management.domain.gateway.OperationLogGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.LogItemDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.LogItemMapper;
import com.xyy.ebike.management.infrastructure.utils.SlsLogUtils;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author wxd
 * @date 2021-11-30 11:18
 */
@Service
public class OperationLogGatewayImpl implements OperationLogGateway {

    @Resource
    private SlsLogUtils slsLogUtils;

    @Resource
    private LogItemMapper logItemMapper;

    @JProfiler
    @Override
    public List<OperationLogEntity> page(SlsLogQueryEntity entity) {
        return slsLogUtils.queryLogs(entity);
    }

    @Override
    public List<LogItemEntity> eventTree(String type) {
        LambdaQueryWrapper<LogItemDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotEmpty(type), LogItemDO::getType, type);
        List<LogItemEntity> logItemEntityList = ConvertorHelper.convert(logItemMapper.selectList(wrapper), LogItemEntity.class);
        return getChild(0L, logItemEntityList);
    }

    @Override
    public List<String> getEventType(Long id) {
        LambdaQueryWrapper<LogItemDO> wrapper = new LambdaQueryWrapper<>();
        List<LogItemEntity> logItemEntityList = ConvertorHelper.convert(logItemMapper.selectList(wrapper), LogItemEntity.class);
        List<String> list = new ArrayList<>();
        list.addAll(logItemEntityList.stream().filter(item -> item.getId().equals(id)).map(LogItemEntity::getEventType).collect(Collectors.toList()));
        return getEventType(id, logItemEntityList, list);
    }

    @Override
    public String getType(Long id) {
        LogItemDO logItemDO = logItemMapper.selectById(id);
        if(logItemDO != null){
            return logItemDO.getEventType();
        }
        return null;
    }

    private List<LogItemEntity> getChild(Long id, List<LogItemEntity> all) {
        List<LogItemEntity> childList = all.stream().filter(item -> item.getParentId().equals(id))
                .collect(Collectors.toList());
        childList.forEach(item -> {
            item.setChildren(getChild(item.getId(), all));
        });
        return childList;
    }

    private List<String> getEventType(Long id, List<LogItemEntity> all, List<String> result) {
        List<LogItemEntity> childList = all.stream().filter(item -> item.getParentId().equals(id))
                .collect(Collectors.toList());
        result.addAll(childList.stream().map(LogItemEntity::getEventType).collect(Collectors.toList()));
        childList.forEach(item -> {
            getEventType(item.getId(), all, result);
        });
        return result;
    }
}
