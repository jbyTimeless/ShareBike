package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/03/22 14:54
 */
@Data
public class CarBindDeviceListCmd  extends Command {

    @NotEmpty
    private List<CarBindDeviceCmd> list;

    @NotNull
    private Long activityId;

}
