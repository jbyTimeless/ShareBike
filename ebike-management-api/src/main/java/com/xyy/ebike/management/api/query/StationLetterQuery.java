package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/18 10:01
 */
@Data
public class StationLetterQuery extends PageQuery {


    /**
     * 消息标题
     */
    private String title;

    /**
     * 编辑人员
     */
    private String updateName;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;
}
