package com.xyy.ebike.management.domain.query;

import com.xyy.dto.PageQuery;
import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:48
 */
@Data
public class TenantDomianPageQuery extends PageQuery {

    private String companyName;

    private String username;

}
