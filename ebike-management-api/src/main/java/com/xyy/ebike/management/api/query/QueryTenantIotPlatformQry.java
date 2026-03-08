package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/20 23:51
 */
@Data
public class QueryTenantIotPlatformQry extends Query {

    /**
     * IOT平台 appId
     */
    @NotEmpty
    private String iotPlatformAppId;


}
