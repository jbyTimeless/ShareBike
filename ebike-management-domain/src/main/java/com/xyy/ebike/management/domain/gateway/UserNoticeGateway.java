package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.UserNoticeEntity;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/17/16:40
 * @Description: des
 */
public interface UserNoticeGateway {

    void addReadRecord(Long userId, Long noticeId);

    List<UserNoticeEntity> getUserNotice(Long userId);
}
