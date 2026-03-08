package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/9/2 10:47
 */
@Data
public class CarListQry extends Query {

    private List<String> carIds;

    private List<String> imeis;
}
