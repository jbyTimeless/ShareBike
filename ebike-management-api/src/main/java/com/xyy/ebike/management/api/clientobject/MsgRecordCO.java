package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/29 10:50
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MsgRecordCO extends BaseCo {
    /**
     * 消息流水ID
     */
    private Long id;

    /**
     * 消息类型
     * #msgType{1系统消息，2短信消息  3APP推送消息}
     */
    private Integer msgType;

    /**
     * 主题
     */
    private String topic;

    /**
     * 发送内容
     需要封装正确格式化: 您好，张三，您有一个新的快递。
     */
    private String content;

    /**
     * 是否已读 1是 0否
     */
    private Boolean izRead;

}
