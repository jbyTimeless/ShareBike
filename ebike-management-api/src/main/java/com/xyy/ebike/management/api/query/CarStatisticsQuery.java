package com.xyy.ebike.management.api.query;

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
public class CarStatisticsQuery extends Query {

    /**
     * 服务区ids
     */
    @NotEmpty
    private List<Long> serviceIds;

}
