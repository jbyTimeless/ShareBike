package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/1 10:22
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MsgTemplateCmd extends Command {
    /**
     * 消息模板ID
     */
    @NotNull(groups = {DeleteGroup.class, UpdateGroup.class})
    private Long id;

    /**
     * 消息类型（与消息模板类型对应）
     */
    @NotNull(groups = {CreateGroup.class, UpdateGroup.class, QueryGroup.class})
    private Integer type;

    @NotNull(groups = {CreateGroup.class, UpdateGroup.class, QueryGroup.class})
    private Integer mode;

    /**
     * 模板内容
     */
    @NotBlank(groups = {CreateGroup.class})
    private String content;

    /**
     * 模板内容
     */
    @NotBlank(groups = {CreateGroup.class})
    private String name;

    /**
     * 模板编码
     */
    @NotBlank(groups = {CreateGroup.class})
    private String templateCode;

    /**
     * 签名
     */
    @NotBlank(groups = {CreateGroup.class})
    private String signName;

    /**
     * 备注
     */
    private String remark;
}
