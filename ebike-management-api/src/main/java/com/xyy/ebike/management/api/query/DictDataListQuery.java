package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/21 20:13
 */
@Data
public class DictDataListQuery extends Query {

    /**
     * 字典类型
     */
    @NotEmpty
    List<String> types;
}
