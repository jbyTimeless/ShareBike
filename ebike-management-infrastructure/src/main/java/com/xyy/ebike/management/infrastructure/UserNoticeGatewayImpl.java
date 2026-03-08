package com.xyy.ebike.management.infrastructure;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.domain.entity.UserNoticeEntity;
import com.xyy.ebike.management.domain.gateway.UserNoticeGateway;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject.UserNoticeDO;
import com.xyy.ebike.management.infrastructure.gatewayimpl.database.mapper.UserNoticeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/17/16:44
 * @Description: des
 */
@Repository
public class UserNoticeGatewayImpl implements UserNoticeGateway {

    @Autowired
    private UserNoticeMapper userNoticeMapper;

    @Override
    public void addReadRecord(Long userId, Long noticeId){
        UserNoticeDO userNoticeDO = userNoticeMapper.selectOne(new LambdaQueryWrapper<UserNoticeDO>()
                .eq(UserNoticeDO::getUserId, userId)
                .eq(UserNoticeDO::getNoticeId, noticeId)
        .select(UserNoticeDO::getNoticeId,
                UserNoticeDO::getUserId)
        .last("limit 1 "));
        if(userNoticeDO == null){
            UserNoticeDO userNoticeDONew = new UserNoticeDO();
            userNoticeDONew.setNoticeId(noticeId);
            userNoticeDONew.setUserId(userId);
            userNoticeMapper.insert(userNoticeDONew);
        }
    }

    @Override
    public List<UserNoticeEntity> getUserNotice(Long userId) {
        return ConvertorHelper.convert(userNoticeMapper.selectList(new LambdaQueryWrapper<UserNoticeDO>()
        .eq(UserNoticeDO::getUserId, userId)), UserNoticeEntity.class);
    }
}
