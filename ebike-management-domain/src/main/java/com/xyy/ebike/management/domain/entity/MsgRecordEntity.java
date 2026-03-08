package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * <p>
 * 消息流水表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class MsgRecordEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 短信流水ID
     */
    private Long id;

    /**
     * 短信模板ID
     */
    private Long msgTemplateId;

    /**
     * 发送渠道
     * #SourceType{APP:应用;SERVICE:服务}
     */
    private String sourceType;

    /**
     * 消息类型
     * #msgType{1系统消息，2短信消息  3APP推送消息}
     */
    private Integer msgType;

    /**
     * 消息类型数组
     * #msgType{1系统消息，2短信消息  3APP推送消息}
     */
    private Integer[] msgTypes;

    /**
     * 主题
     */
    private String topic;

    /**
     * 参数
     * 需要封装为{‘key’:’value’, ...}格式且key必须有序
     */
    private String templateParams;

    /**
     * 发送时间
     */
    private LocalDateTime sendTime;

    /**
     * 发送内容
     * 需要封装正确格式化: 您好，张三，您有一个新的快递。
     */
    private String content;

    /**
     * 接收人
     */
    private String receivePin;

    /**
     * 是否已读 1是 0否
     */
    private Boolean izRead;


    /**
     * 是否成功
     */
    private Boolean izSuccess;

    /**
     * 未读消息数量
     */
    private Integer count;

}
