package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.MsgRecordApi;
import com.xyy.ebike.management.api.clientobject.MsgRecordCO;
import com.xyy.ebike.management.api.clientobject.MsgRecordCountCO;
import com.xyy.ebike.management.api.query.JudgeIsReadMsgQuery;
import com.xyy.ebike.management.api.query.MsgRecordPageQuery;
import com.xyy.ebike.management.api.query.MsgRecordQuery;
import com.xyy.ebike.management.app.MsgRecordService;


import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 消息流水表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
@RestController
public class MsgRecordController implements MsgRecordApi {

    @Autowired
    private MsgRecordService msgRecordService;

    @JProfiler
    @Override
    public Result<PageDTO<MsgRecordCO>> getPageList(MsgRecordPageQuery query) {
        return ResultHelper.success(msgRecordService.getPageList(query));
    }

    @JProfiler
    @Override
    public Result<MsgRecordCO> getById(MsgRecordQuery query) {
        return ResultHelper.success(msgRecordService.getById(query.getId()));
    }

    @JProfiler
    @Override
    public Result<MsgRecordCountCO> judgeIsHaveNoReadMsg(JudgeIsReadMsgQuery query) {
        return ResultHelper.success(msgRecordService.judgeIsHaveNoReadMsg(query));
    }

}
