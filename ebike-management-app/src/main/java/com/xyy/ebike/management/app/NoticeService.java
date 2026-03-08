package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.notice.NoticeCmd;
import com.xyy.ebike.management.api.notice.NoticeCo;
import com.xyy.ebike.management.api.notice.NoticePageQuery;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/16/17:42
 * @Description: des
 */
public interface NoticeService {

    PageDTO<NoticeCo> getPage(NoticePageQuery pageQuery);

    NoticeCo detail(NoticeCmd cmd);
}
