package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.StationLetterEntity;
import com.xyy.ebike.management.domain.gateway.StationLetterRecordGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BaseDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StationLetterRecordDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StationLetterRecordMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/21 9:51
 */
@Service
public class StationLetterRecordGatewayImpl implements StationLetterRecordGateway {

    @Resource
    private StationLetterRecordMapper stationLetterRecordMapper;

    @Override
    public Long create(StationLetterEntity entity) {
        StationLetterRecordDO stationLetterRecordDO = ConvertorHelper.copyProperties(entity,StationLetterRecordDO.class);
        stationLetterRecordMapper.insert(stationLetterRecordDO);
        return stationLetterRecordDO.getId();
    }

    @Override
    public PageDTO<StationLetterEntity> pageList(Integer pageNum, Integer pageSize, StationLetterEntity entity) {
        Page page = new Page(pageNum,pageSize);
        LambdaQueryWrapper wrapper = new LambdaQueryWrapper<StationLetterRecordDO>()
                .like(StringUtils.isNotEmpty(entity.getTitle()),StationLetterRecordDO::getTitle,entity.getTitle())
                .in(StringUtils.isNotEmpty(entity.getUserPins()), BaseDO::getUpdatedPin,entity.getUserPins())
                .between(StringUtils.isNotNull(entity.getStartTime()) && StringUtils.isNotNull(entity.getEndTime()),
                        BaseDO::getUpdatedAt,entity.getStartTime(),entity.getEndTime());
        Page<StationLetterRecordDO> list = stationLetterRecordMapper.selectPage(page,wrapper);
        return ConvertorHelper.convert(list,StationLetterEntity.class);
    }

    @Override
    public StationLetterEntity getById(Long id) {
        StationLetterRecordDO stationLetterRecordDO = stationLetterRecordMapper.selectById(id);
        return ConvertorHelper.copyProperties(stationLetterRecordDO,StationLetterEntity.class);
    }
}
