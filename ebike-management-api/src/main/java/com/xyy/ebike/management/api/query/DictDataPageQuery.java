package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/27 19:39
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DictDataPageQuery extends PageQuery {

    /**
     * 字典类型
     */
    private String type;

    /**
     * 字典标签
     */
    private String label;

    /**
     * 状态（1正常 0停用）
     */
    private Boolean status;
}
