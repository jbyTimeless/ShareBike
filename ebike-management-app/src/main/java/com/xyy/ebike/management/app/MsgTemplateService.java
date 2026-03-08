package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.SendModeEnableCo;
import com.xyy.ebike.management.api.dto.MsgSendCmd;
import com.xyy.ebike.management.api.dto.MsgTemplateCmd;
import com.xyy.ebike.management.api.clientobject.MsgTemplateCO;
import com.xyy.ebike.management.api.query.MsgTemplateQuery;

import java.util.List;

/**
 * <p>
 * 消息模板表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
public interface MsgTemplateService {

    /**
     * 新增消息模板
     * @param cmd
     * @return
     */
    Boolean create(MsgTemplateCmd cmd);

    /**
     * 更新短信模板
     * @param cmd
     * @return
     */
    Integer update(MsgTemplateCmd cmd);

    /**
     * 获取消息模板列表
     * @return
     */
    List<MsgTemplateCO> getList(MsgTemplateQuery query);

    /**
     * 根据类型获取短信模板详细信息
     * @param type
     * @return
     */
    MsgTemplateCO getDetail(Integer type,Integer mode);

    /**
     * 发送消息
     * @param cmd
     * @return
     */
    Boolean sendMsg(MsgSendCmd cmd);

    /**
     * 获取发送类型
     * @param type
     * @return
     */
    SendModeEnableCo getSendMode(Integer type);

}
