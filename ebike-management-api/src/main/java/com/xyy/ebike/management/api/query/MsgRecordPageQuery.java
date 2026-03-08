package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotEmpty;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/29 10:56
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MsgRecordPageQuery extends PageQuery {

    /**
     * 消息类型 1系统消息，2短信消息  3APP推送消息
     */
    @NotEmpty
    private Integer[] msgTypes;
}
