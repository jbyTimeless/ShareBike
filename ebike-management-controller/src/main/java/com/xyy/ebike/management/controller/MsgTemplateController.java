package com.xyy.ebike.management.controller;


import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.MsgTemplateApi;
import com.xyy.ebike.management.api.clientobject.SendModeEnableCo;
import com.xyy.ebike.management.api.dto.MsgSendCmd;
import com.xyy.ebike.management.api.dto.MsgTemplateCmd;
import com.xyy.ebike.management.api.clientobject.MsgTemplateCO;
import com.xyy.ebike.management.api.query.MsgTemplateQuery;
import com.xyy.ebike.management.app.MsgTemplateService;


import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 消息模板表 前端控制器
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
@RestController
public class MsgTemplateController implements MsgTemplateApi {

    @Autowired
    private MsgTemplateService msgTemplateService;

    @JProfiler
    @Override
    public Result<Boolean> create(MsgTemplateCmd cmd) {
        return ResultHelper.success(msgTemplateService.create(cmd));
    }

    @JProfiler
    @Override
    public Result<Integer> update(MsgTemplateCmd cmd) {
        return ResultHelper.success(msgTemplateService.update(cmd));
    }

    @JProfiler
    @Override
    public Result<List<MsgTemplateCO>> getList(MsgTemplateQuery query) {
        return ResultHelper.success(msgTemplateService.getList(query));
    }

    @JProfiler
    @Override
    public Result<MsgTemplateCO> getDetail(MsgTemplateCmd cmd) {
        return ResultHelper.success(msgTemplateService.getDetail(cmd.getType(),cmd.getMode()));
    }

    @JProfiler
    @Override
    public Result<Boolean> sendMsg(MsgSendCmd cmd) {
        return ResultHelper.success(msgTemplateService.sendMsg(cmd));
    }

    @JProfiler
    @Override
    public Result<SendModeEnableCo> getSendMode(MsgTemplateCmd cmd) {
        return ResultHelper.success(msgTemplateService.getSendMode(cmd.getType()));
    }
}
