package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.NoticeApi;
import com.xyy.ebike.management.api.notice.NoticeCmd;
import com.xyy.ebike.management.api.notice.NoticeCo;
import com.xyy.ebike.management.api.notice.NoticePageQuery;
import com.xyy.ebike.management.app.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/16/17:36
 * @Description: des
 */
@RestController
public class NoticeController implements NoticeApi {

    @Autowired
    private NoticeService noticeService;

    @Override
    public Result<PageDTO<NoticeCo>> getPage(NoticePageQuery pageQuery) {
        return ResultHelper.success(noticeService.getPage(pageQuery));
    }

    @Override
    public Result<NoticeCo> detail(NoticeCmd cmd) {
        return ResultHelper.success(noticeService.detail(cmd));
    }
}
