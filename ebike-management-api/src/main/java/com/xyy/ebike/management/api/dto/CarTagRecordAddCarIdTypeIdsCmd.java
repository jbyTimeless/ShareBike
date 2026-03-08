package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/11/26 19:04
 */
@Data
public class CarTagRecordAddCarIdTypeIdsCmd extends Command {

    @NotNull
    private Long serviceId;

    private Long maintainAreaId;
    @NotBlank
    private String carId;

    @NotNull
    private List<Integer> typeIds;
}
