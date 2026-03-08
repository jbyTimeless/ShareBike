package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/17 10:58
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RepairConfigQuery extends Query {

    private String carModel;
}
