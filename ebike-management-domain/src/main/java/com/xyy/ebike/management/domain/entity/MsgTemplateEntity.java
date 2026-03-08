package com.xyy.ebike.management.domain.entity;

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
public class MsgTemplateEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 消息模板ID
     */
    private Long id;

    /**
     * 消息类型（见字典sys_msg_type）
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

    private Boolean izSys;
    private Boolean izSms;
    private Boolean izApp;


}
