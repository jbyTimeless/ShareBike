package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.domain.entity.PersonalizeConfigEntity;
import com.xyy.ebike.management.domain.entity.UserShortcutEntity;
import com.xyy.ebike.management.domain.gateway.UserShortcutGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.UserShortcutDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.UserShortcutMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/19/11:25
 * @Description: des
 */
@Repository
public class UserShortcutGatewayImpl implements UserShortcutGateway {

    @Autowired
    private UserShortcutMapper userShortcutMapper;

    @Override
    public void addOrUpdate(Long serviceId, Long userId, List<String> codesList,Integer type) {
        UserShortcutDO shortcutDO = userShortcutMapper.selectOne(new LambdaQueryWrapper<UserShortcutDO>()
        .eq(UserShortcutDO::getUserId, userId)
        .eq(UserShortcutDO::getServiceId, serviceId)
        .eq(UserShortcutDO::getType,type)
        .select(UserShortcutDO::getUserId)
        .last("limit 1"));
        if(shortcutDO == null ){
            UserShortcutDO userShortcutDO = new UserShortcutDO();
            userShortcutDO.setUserId(userId);
            userShortcutDO.setType(type);
            userShortcutDO.setServiceId(serviceId);
            userShortcutDO.setCodes(JSON.toJSONString(codesList));
            userShortcutMapper.insert(userShortcutDO);
        }else {
            userShortcutMapper.update(new UserShortcutDO(), new LambdaUpdateWrapper<UserShortcutDO>()
            .eq(UserShortcutDO::getUserId, userId)
            .eq(UserShortcutDO::getServiceId, serviceId)
            .eq(UserShortcutDO::getType,type)
            .set(UserShortcutDO::getCodes, JSON.toJSONString(codesList)));
        }
    }

    @Override
    public UserShortcutEntity getOne(Long serviceId, Long userId, Integer type) {
        UserShortcutDO shortcutDO = userShortcutMapper.selectOne(new LambdaQueryWrapper<UserShortcutDO>()
                .eq(UserShortcutDO::getUserId, userId)
                .eq(UserShortcutDO::getServiceId, serviceId)
                .eq(UserShortcutDO::getType,type)
                .last("limit 1"));
        UserShortcutEntity shortcutEntity = ConvertorHelper.copyProperties(shortcutDO, UserShortcutEntity.class);
        if(shortcutDO == null ){
            shortcutEntity = new UserShortcutEntity();
            shortcutEntity.setUserId(userId);
            shortcutEntity.setServiceId(serviceId);
            shortcutEntity.setIzDefault(true);
        }else {
            shortcutEntity.setIzDefault(false);
            shortcutEntity.setCodes(JSON.parseObject(shortcutDO.getCodes(), List.class));
        }
        return shortcutEntity;
    }

    @Override
    public PersonalizeConfigEntity getOnePersonalizeConfig(Long serviceId, Long userId, Integer type) {
        UserShortcutDO shortcutDO = userShortcutMapper.selectOne(new LambdaQueryWrapper<UserShortcutDO>()
                .eq(UserShortcutDO::getUserId, userId)
                .eq(UserShortcutDO::getServiceId, serviceId)
                .eq(UserShortcutDO::getType,type)
                .last("limit 1"));
        PersonalizeConfigEntity shortcutEntity = ConvertorHelper.copyProperties(shortcutDO, PersonalizeConfigEntity.class);
        if(shortcutDO == null ){
            shortcutEntity = new PersonalizeConfigEntity();
            shortcutEntity.setUserId(userId);
            shortcutEntity.setServiceId(serviceId);
            shortcutEntity.setIzDefault(true);
        }else {
            shortcutEntity.setIzDefault(false);
        }
        return shortcutEntity;
    }

    @Override
    public void addOrUpdate(Long serviceId, Long userId, String codes,Integer type) {
        UserShortcutDO shortcutDO = userShortcutMapper.selectOne(new LambdaQueryWrapper<UserShortcutDO>()
                .eq(UserShortcutDO::getUserId, userId)
                .eq(UserShortcutDO::getServiceId, serviceId)
                .eq(UserShortcutDO::getType,type)
                .select(UserShortcutDO::getUserId)
                .last("limit 1"));
        if(shortcutDO == null ){
            UserShortcutDO userShortcutDO = new UserShortcutDO();
            userShortcutDO.setUserId(userId);
            userShortcutDO.setType(type);
            userShortcutDO.setServiceId(serviceId);
            userShortcutDO.setCodes(codes);
            userShortcutMapper.insert(userShortcutDO);
        }else {
            userShortcutMapper.update(new UserShortcutDO(), new LambdaUpdateWrapper<UserShortcutDO>()
                    .eq(UserShortcutDO::getUserId, userId)
                    .eq(UserShortcutDO::getServiceId, serviceId)
                    .eq(UserShortcutDO::getType,type)
                    .set(UserShortcutDO::getCodes, codes));
        }
    }

}
