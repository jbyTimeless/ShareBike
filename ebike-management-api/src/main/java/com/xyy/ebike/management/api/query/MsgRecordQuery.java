package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/24 18:03
 */
@Data
public class MsgRecordQuery extends Query {
    /**
     * 消息记录主键
     */
    @NotNull
    private Long id;
}
