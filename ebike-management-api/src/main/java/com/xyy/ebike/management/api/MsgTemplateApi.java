package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.MsgTemplateCO;
import com.xyy.ebike.management.api.clientobject.SendModeEnableCo;
import com.xyy.ebike.management.api.dto.MsgSendCmd;
import com.xyy.ebike.management.api.dto.MsgTemplateCmd;
import com.xyy.ebike.management.api.query.MsgTemplateQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;
import java.util.List;

/**
 * 消息模板
 * @author liu'li'yi
 * @description
 * @date 2021/11/1 10:29
 */
@FeignClient(name = "ebike-management", contextId = "msgTemplate")
public interface MsgTemplateApi {

    @PostMapping("msg-template/create")
    Result<Boolean> create(@RequestBody @Validated(CreateGroup.class) MsgTemplateCmd cmd);

    @PostMapping("msg-template/update")
    Result<Integer> update(@RequestBody @Validated(UpdateGroup.class) MsgTemplateCmd cmd);

    @PostMapping("msg-template/list")
    Result<List<MsgTemplateCO>> getList(@RequestBody MsgTemplateQuery query);

    @PostMapping("msg-template/getDetail")
    Result<MsgTemplateCO> getDetail(@RequestBody @Validated(QueryGroup.class) MsgTemplateCmd cmd);

    /**
     * 发送消息
     * @description
     * @author chenll
     * @createTime 2021/11/3 16:45
     */
    @PostMapping("msg-template/sendMsg")
    Result<Boolean> sendMsg(@RequestBody @Valid MsgSendCmd cmd);

    /**
     * 获取发送方式
     * @param cmd
     * @return
     */
    @PostMapping("msg-template/getSendMode")
    Result<SendModeEnableCo> getSendMode(@RequestBody MsgTemplateCmd cmd);
}
