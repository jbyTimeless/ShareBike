package com.xyy.ebike.management.api.clientobject;

import com.alibaba.fastjson.JSONObject;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/1 15:11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MsgTemplateCO extends BaseCo {
    /**
     * 消息模板ID
     */
    private Long id;

    /**
     * 消息类型
     */
    private Integer type;

    private Integer mode;

    /**
     * 消息模板名称
     */
    private String name;

    /**
     * 消息模板
     */
    private String content;

    /**
     * 状态（1正常 0停用）
     */
    private Boolean status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 模板参数
     */
    private JSONObject templateParams;

    /**
     * 模板编码
     */
    private String templateCode;

    /**
     * 签名
     */
    private String signName;
}
