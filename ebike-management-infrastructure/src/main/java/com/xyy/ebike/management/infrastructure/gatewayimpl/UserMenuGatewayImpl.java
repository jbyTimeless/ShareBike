package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.domain.entity.UserMenuEntity;
import com.xyy.ebike.management.domain.gateway.UserMenuGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.UserMenuDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.UserMenuMapper;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wxd
 * @date 2022-02-21 10:18
 */
@Service
public class UserMenuGatewayImpl implements UserMenuGateway {

    @Resource
    private UserMenuMapper userMenuMapper;


    @Override
    @JProfiler
    @Transactional
    public Boolean save(Long userId, String[] perms, Integer type) {
        LambdaQueryWrapper<UserMenuDO> wrapper = new LambdaQueryWrapper<>();
        userMenuMapper.delete(wrapper.eq(UserMenuDO::getUserId, userId).eq(UserMenuDO::getType, type));
        for (int i = 0; i < perms.length; i++) {
            userMenuMapper.insert(new UserMenuDO().setUserId(userId).setPerms(perms[i]).setType(type));
        }
        return true;
    }

    @Override
    public String[] navigation(Long userId) {
        return userNav(userId).stream().map(UserMenuEntity::getPerms).toArray(String[]::new);
    }

    @Override
    public List<UserMenuEntity> userNav(Long userId) {
        LambdaQueryWrapper<UserMenuDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserMenuDO::getUserId, userId);
        return ConvertorHelper.convert(userMenuMapper.selectList(wrapper), UserMenuEntity.class);
    }
}
