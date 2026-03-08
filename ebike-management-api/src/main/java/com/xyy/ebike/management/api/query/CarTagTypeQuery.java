package com.xyy.ebike.management.api.query;


import com.xyy.dto.Query;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;


/**
 * 车辆标签类型查询
 * @author liu'jia'qing
 * @date 2022/4/18 13:49
 */
@Data
public class CarTagTypeQuery extends Query {

    private Boolean izEnable;

    private List<Integer> typeIds;

}
