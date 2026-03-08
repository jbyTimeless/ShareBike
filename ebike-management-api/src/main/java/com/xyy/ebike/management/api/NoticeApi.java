package com.xyy.ebike.management.api;

import com.xyy.dto.*;
import com.xyy.ebike.management.api.notice.NoticeCmd;
import com.xyy.ebike.management.api.notice.NoticeCo;
import com.xyy.ebike.management.api.notice.NoticePageQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/16/17:26
 * @Description: des
 */
@FeignClient(name = "ebike-management")
public interface NoticeApi {

    @PostMapping("/notice/page")
    public Result<PageDTO<NoticeCo>> getPage(@RequestBody @Validated NoticePageQuery pageQuery);

    @PostMapping("/notice/detail")
    public Result<NoticeCo> detail(@RequestBody @Validated NoticeCmd cmd);

}
