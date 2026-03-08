package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.MsgRecordCO;
import com.xyy.ebike.management.api.clientobject.MsgRecordCountCO;
import com.xyy.ebike.management.api.query.JudgeIsReadMsgQuery;
import com.xyy.ebike.management.api.query.MsgRecordPageQuery;
import com.xyy.ebike.management.api.query.MsgRecordQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/29 10:41
 */
@FeignClient(name = "ebike-management", contextId = "msgRecord")
public interface MsgRecordApi {

    @PostMapping("msg-record/list")
    Result<PageDTO<MsgRecordCO>> getPageList(@RequestBody @Valid MsgRecordPageQuery query);

    @PostMapping("msg-record/getById")
    Result<MsgRecordCO> getById(@RequestBody @Valid MsgRecordQuery query);

    @PostMapping("msg-record/judgeIsHaveNoReadMsg")
    Result<MsgRecordCountCO> judgeIsHaveNoReadMsg(@RequestBody @Valid JudgeIsReadMsgQuery query);

}
