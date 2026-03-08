package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author wxd
 * @date 2021-11-30 11:19
 */
@Data
@Accessors(chain = true)
public class LogItemCo {

    private Long id;

    private Long parentId;

    private String type;

    /**
     * 事件类型
     */
    private String eventType;

    /**
     * 事件名称
     */
    private String eventName;

    private List<LogItemCo> children;

}
