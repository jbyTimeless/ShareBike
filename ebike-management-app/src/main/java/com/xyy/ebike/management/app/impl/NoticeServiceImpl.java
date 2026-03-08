package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.notice.NoticeCmd;
import com.xyy.ebike.management.api.notice.NoticeCo;
import com.xyy.ebike.management.api.notice.NoticePageQuery;
import com.xyy.ebike.management.app.NoticeService;
import com.xyy.ebike.management.domain.entity.NoticeEntity;
import com.xyy.ebike.management.domain.entity.UserEntity;
import com.xyy.ebike.management.domain.entity.UserNoticeEntity;
import com.xyy.ebike.management.domain.gateway.NoticeGateway;
import com.xyy.ebike.management.domain.gateway.UserGateway;
import com.xyy.ebike.management.domain.gateway.UserNoticeGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/16/17:48
 * @Description: des
 */
@Service
public class NoticeServiceImpl implements NoticeService {

    @Autowired
    private NoticeGateway noticeGateway;
    @Autowired
    private UserNoticeGateway userNoticeGateway;
    @Autowired
    private UserGateway userGateway;

    @Override
    public PageDTO<NoticeCo> getPage(NoticePageQuery pageQuery) {
        PageDTO<NoticeEntity> noticeEntityPage = noticeGateway.getPage(pageQuery.getPageNum(), pageQuery.getPageSize());
        // 判断用户是否已读未读
        UserEntity userEntity = userGateway.getUserByPin(CommandContextHolder.getPin());
        List<UserNoticeEntity> userNoticeEntities = userNoticeGateway.getUserNotice(userEntity.getId());
        List<Long> noticeIds = userNoticeEntities.stream().map(UserNoticeEntity::getNoticeId).collect(Collectors.toList());
        return ConvertorHelper.convert(noticeEntityPage, n->{
            NoticeCo co = ConvertorHelper.copyProperties(n, NoticeCo.class);
            co.setIzNew(1); // 默认新
            // 包含此id 说明不是新的
            if(noticeIds.contains(co.getId())){
                co.setIzNew(0);
            }
            return co;
        });
    }

    @Override
    public NoticeCo detail(NoticeCmd cmd) {
        // 新增一次点击记录
        noticeGateway.click(cmd.getId());
        // 标记已读
        UserEntity userEntity = userGateway.getUserByPin(CommandContextHolder.getPin());
        userNoticeGateway.addReadRecord(userEntity.getId(), cmd.getId());
        return ConvertorHelper.copyProperties(noticeGateway.detail(cmd.getId()), NoticeCo.class);
    }
}
