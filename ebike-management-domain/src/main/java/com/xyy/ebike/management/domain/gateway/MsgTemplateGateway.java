package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.MsgTemplateEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/8 14:15
 */
public interface MsgTemplateGateway {

    /**
     * 新增租户后初始化模板
     *
     * @param tenantId 新增的租户id
     */
    void installTemplate(String tenantId, String pin, String smsSignName);

    /**
     * 新增短信模板
     *
     * @param entity
     * @return
     */
    Boolean create(MsgTemplateEntity entity);

    /**
     * 更新短信模板
     *
     * @param entity
     * @return
     */
    Integer update(MsgTemplateEntity entity);

    /**
     * 获取消息模板列表
     *
     * @return
     */
    List<MsgTemplateEntity> getList();

    /**
     * 根据类型获取短信模板详细信息
     *
     * @param type
     * @return
     */
    MsgTemplateEntity getDetail(Integer type, Integer mode);

    /**
     * 根据类型获取短信模板详细信息
     *
     * @param type
     * @return
     */
    List<MsgTemplateEntity> getByType(Integer type);

    /**
     * 根据id获取消息模板
     *
     * @param id
     * @return
     */
    MsgTemplateEntity selectById(Long id);
}
