package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/27 17:08
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DictTypePageQuery extends PageQuery {

    /**
     * 字典名称
     */
    private String name;

    /**
     * 字典类型
     */
    private String type;

    /**
     * 状态（1正常 0停用）
     */
    private Boolean status;


}
