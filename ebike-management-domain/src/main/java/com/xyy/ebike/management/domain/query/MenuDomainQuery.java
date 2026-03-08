package com.xyy.ebike.management.domain.query;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/4 9:57
 */
@Data
@Accessors(chain = true)
public class MenuDomainQuery {

    private String name;

    private Boolean status;

    private String type;
}
