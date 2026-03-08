package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Query;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/03/29/17:33
 * @Description: des
 */
@Data
public class TenantMultiServerQry extends Query {

    @NotBlank
    private String tenantId;
}
