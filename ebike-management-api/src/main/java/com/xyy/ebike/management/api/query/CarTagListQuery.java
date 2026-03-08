package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

import java.util.List;

/**
 * TODO
 *
 * @author yan'yu
 * @date 2022/11/16 10:22
 */
@Data
public class CarTagListQuery extends Query {

    private List<Integer> carTagIds;
}
