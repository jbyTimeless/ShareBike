package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import com.xyy.ebike.management.domain.enums.MsgTypeEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 消息模板表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_msg_template")
public class MsgTemplateDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 消息模板ID
     */
    private Long id;

    /**
     * {@link MsgTypeEnum}
     * 消息类型
     */
    private Integer type;

    /**
     * 发送方式(1系统消息，2短信消息  3APP推送消息)
     */
    private Integer mode;


    /**
     * 模板名称
     */
    private String name;

    /**
     * 模板内容
     */
    private String content;

    /**
     * 模板参数
     */
    private String templateParams;

    /**
     * 模板编码
     */
    private String templateCode;

    /**
     * 签名
     */
    private String signName;

    /**
     * 备注
     */
    private String remark;


}
