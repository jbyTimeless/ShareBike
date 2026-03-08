package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/8 20:08
 */
@Data
public class DeviceExportImeiQuery extends Query {

    @NotBlank
    private String deviceVersion;
}
