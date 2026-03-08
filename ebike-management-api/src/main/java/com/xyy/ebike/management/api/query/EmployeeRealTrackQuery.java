package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/9 11:32
 */
@Data
public class EmployeeRealTrackQuery extends Query {

    private String userPin;

    private Long serviceId;
}
