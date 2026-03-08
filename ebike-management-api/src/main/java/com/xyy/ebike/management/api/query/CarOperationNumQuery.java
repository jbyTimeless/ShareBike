package com.xyy.ebike.management.api.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.dto.Query;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/14 10:55
 */
@Data
public class CarOperationNumQuery extends Query {

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * 服务区ids
     */
    @NotEmpty
    private List<Long> serviceIds;

}
