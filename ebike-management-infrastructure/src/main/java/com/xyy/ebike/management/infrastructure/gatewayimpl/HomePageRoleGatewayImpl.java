package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.HomePageRoleEntity;
import com.xyy.ebike.management.domain.gateway.HomePageRoleGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.HomePageRoleDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.HomePageRoleMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName HomePageRoleGatewayImpl.java
 * @Description
 * @createTime 2022年01月13日 18:04:00
 */
@Service
public class HomePageRoleGatewayImpl implements HomePageRoleGateway {
    @Resource
    private HomePageRoleMapper homePageRoleMapper;

    @JProfiler
    @Override
    public void addOrUpdate(HomePageRoleEntity copyProperties) {
        HomePageRoleDO homePageRoleDO = homePageRoleMapper.selectOne(new LambdaQueryWrapper<HomePageRoleDO>().eq(HomePageRoleDO::getRoleId, copyProperties.getRoleId()));
        if (homePageRoleDO == null) {
            // add
            homePageRoleDO = ConvertorHelper.copyProperties(copyProperties, HomePageRoleDO.class);
            homePageRoleDO.setTabCodeList(JSON.toJSONString(copyProperties.getTabCodeList()));
            homePageRoleMapper.insert(homePageRoleDO);
        } else {
            // update
            homePageRoleDO.setTabCodeList(JSON.toJSONString(copyProperties.getTabCodeList()));
            homePageRoleMapper.updateById(homePageRoleDO);
        }
    }

    @Override
    public HomePageRoleEntity getByRoleId(Long id) {
        HomePageRoleDO homePageRoleDO = homePageRoleMapper.selectOne(new LambdaQueryWrapper<HomePageRoleDO>().eq(HomePageRoleDO::getRoleId, id));
        if (homePageRoleDO == null) {
            return new HomePageRoleEntity();
        }
        HomePageRoleEntity homePageRoleEntity = ConvertorHelper.copyProperties(homePageRoleDO, HomePageRoleEntity.class);
        String tabCodeList = homePageRoleDO.getTabCodeList();
        homePageRoleEntity.setTabCodeList(StringUtils.isNotBlank(tabCodeList) ? JSON.parseArray(tabCodeList, String.class) : new ArrayList<>());
        return homePageRoleEntity;
    }
}
