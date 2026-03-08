package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;


import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/4 9:38
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MenuQuery extends Query {

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 菜单状态
     */
    private Boolean status;
}
