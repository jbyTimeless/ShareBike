package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:48
 */
@Data
public class PageQueryTenantQry extends PageQuery {

    private String companyName;

    private String username;

}
