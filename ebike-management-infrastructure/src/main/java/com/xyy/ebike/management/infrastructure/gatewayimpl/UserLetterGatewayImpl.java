package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.UserLetterEntity;
import com.xyy.ebike.management.domain.gateway.UserLetterGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.UserLetterDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.UserLetterMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/21 9:52
 */
@Service
public class UserLetterGatewayImpl implements UserLetterGateway {

    @Resource
    private UserLetterMapper userLetterMapper;

    @Override
    public Integer create(UserLetterEntity entity) {
        UserLetterDO userLetterDO = ConvertorHelper.copyProperties(entity,UserLetterDO.class);
        return userLetterMapper.insert(userLetterDO);
    }

    @Override
    public List<UserLetterEntity> countByRecordId(List<Long> recordIds) {
        QueryWrapper<UserLetterDO> queryWrapper = new QueryWrapper();
        queryWrapper.select("count(user_pin) as count","station_letter_record_id");
        queryWrapper.in(StringUtils.isNotNull(recordIds),"station_letter_record_id",recordIds);
        queryWrapper.groupBy("station_letter_record_id");
        List<UserLetterDO> userLetterDOS = userLetterMapper.selectList(queryWrapper);
        return ConvertorHelper.convert(userLetterDOS,UserLetterEntity.class);
    }

    @Override
    public List<UserLetterEntity> listByRecordId(Long recordId) {
        List<UserLetterDO> userLetterDOList = userLetterMapper.selectList(new LambdaQueryWrapper<UserLetterDO>().eq(UserLetterDO::getStationLetterRecordId,recordId));
        return ConvertorHelper.convert(userLetterDOList,UserLetterEntity.class);
    }
}
