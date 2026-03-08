package com.xyy.ebike.management.api.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/05/31 17:54
 */
@Data
public class UpdateExpirationTime extends BaseCmd{

    /**
     * 车辆编号
     */
    @NotBlank
    private String carId;

    /**
     * 骑行结束时间
     */
    @NotNull
    private LocalDateTime endTime;
}
