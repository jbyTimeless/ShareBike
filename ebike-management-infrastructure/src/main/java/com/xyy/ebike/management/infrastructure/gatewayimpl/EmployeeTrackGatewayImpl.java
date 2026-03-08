package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.EmployeeTrackEntity;
import com.xyy.ebike.management.domain.gateway.EmployeeTrackGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.EmployeeTrackDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.EmployeeTrackMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/6 17:52
 */
@Service
public class EmployeeTrackGatewayImpl implements EmployeeTrackGateway {

    @Resource
    private EmployeeTrackMapper employeeTrackMapper;

    @Override
    public Boolean creat(EmployeeTrackEntity entity) {
        int count = employeeTrackMapper.insert(ConvertorHelper.copyProperties(entity, EmployeeTrackDO.class));
        return count > 0;
    }

    @JProfiler
    @Override
    public List<EmployeeTrackEntity> getList(EmployeeTrackEntity entity) {
        LambdaQueryWrapper<EmployeeTrackDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotEmpty(entity.getUserPin()), EmployeeTrackDO::getUserPin,entity.getUserPin())
                .between(StringUtils.isNotNull(entity.getStartTime()) && StringUtils.isNotNull(entity.getEndTime()),
                        EmployeeTrackDO::getCreatedAt,entity.getStartTime(), entity.getEndTime());
        List<EmployeeTrackDO> list = employeeTrackMapper.selectList(wrapper);
        return ConvertorHelper.convert(list,EmployeeTrackEntity.class);
    }

    @JProfiler
    @Override
    public List<EmployeeTrackEntity> getByUserPin(List<String> userPins) {
        QueryWrapper<EmployeeTrackDO> queryWrapper = new QueryWrapper();
        queryWrapper.select("max(id) as id","user_pin");
        queryWrapper.in(StringUtils.isNotEmpty(userPins),"user_pin",userPins);
        queryWrapper.groupBy("user_pin");
        List<EmployeeTrackDO> employeeTrackDOList = employeeTrackMapper.selectList(queryWrapper);
        return ConvertorHelper.convert(employeeTrackDOList,EmployeeTrackEntity.class);
    }

    @Override
    public List<EmployeeTrackEntity> getRealLocal(List<String> userPins, List<Long> ids) {
        List<EmployeeTrackDO> list = employeeTrackMapper.selectList(new LambdaQueryWrapper<EmployeeTrackDO>()
                .in(EmployeeTrackDO::getUserPin,userPins).in(EmployeeTrackDO::getId,ids));
        return ConvertorHelper.convert(list,EmployeeTrackEntity.class);
    }

}
