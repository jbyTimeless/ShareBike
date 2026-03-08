package com.xyy.ebike.management.api.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/04/25 11:44
 */
@Data
public class TenantAppConfigCmd extends BaseCmd{

    @NotBlank
    private String json;

}
