package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.NoticeEntity;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/16/17:51
 * @Description: des
 */
public interface NoticeGateway {

    PageDTO<NoticeEntity> getPage(Integer pageNum, Integer pageSize);

    NoticeEntity detail(Long noticeId);

    void click(Long noticeId);
}
