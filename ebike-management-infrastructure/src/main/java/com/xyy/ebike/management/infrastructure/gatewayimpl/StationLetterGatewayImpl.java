package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.StationLetterEntity;
import com.xyy.ebike.management.domain.gateway.StationLetterGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.BaseDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.StationLetterDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.StationLetterMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/18 11:08
 */
@Service
public class StationLetterGatewayImpl implements StationLetterGateway {

    @Resource
    private StationLetterMapper stationLetterMapper;

    @Resource
    private UserGateway userGateway;

    @Override
    public Long create(StationLetterEntity entity) {
        StationLetterDO stationLetterDO = ConvertorHelper.copyProperties(entity,StationLetterDO.class);
        stationLetterMapper.insert(stationLetterDO);
        return stationLetterDO.getId();
    }

    @Override
    public void delete(Long id) {
        stationLetterMapper.deleteById(id);
    }

    @Override
    public void update(StationLetterEntity entity) {
        stationLetterMapper.updateById(ConvertorHelper.copyProperties(entity,StationLetterDO.class));
    }

    @Override
    public StationLetterEntity selectById(Long id) {
        StationLetterDO stationLetterDO = stationLetterMapper.selectById(id);
        return ConvertorHelper.copyProperties(stationLetterDO,StationLetterEntity.class);
    }

    @Override
    public PageDTO<StationLetterEntity> pageList(StationLetterEntity entity, Integer pageNum, Integer pageSize) {
        Page page = new Page(pageNum,pageSize);
        LambdaQueryWrapper wrapper = new LambdaQueryWrapper<StationLetterDO>()
                .like(StringUtils.isNotEmpty(entity.getTitle()),StationLetterDO::getTitle,entity.getTitle())
                .in(StringUtils.isNotEmpty(entity.getUserPins()),BaseDO::getUpdatedPin,entity.getUserPins())
                .between(StringUtils.isNotNull(entity.getStartTime()) && StringUtils.isNotNull(entity.getEndTime()),
                        BaseDO::getUpdatedAt,entity.getStartTime(),entity.getEndTime());
        Page<StationLetterDO> list = stationLetterMapper.selectPage(page,wrapper);
        return ConvertorHelper.convert(list,StationLetterEntity.class);
    }

}
