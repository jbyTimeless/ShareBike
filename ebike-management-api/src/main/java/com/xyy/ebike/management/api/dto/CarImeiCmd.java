package com.xyy.ebike.management.api.dto;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/06/01 15:34
 */
@Data
public class CarImeiCmd extends BaseCmd {

    @NotEmpty
    private List<String> imeiList;
}
