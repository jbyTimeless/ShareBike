package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/6/1 11:49
 */
@Data
public class CarTagRecordDelCmd extends Command {

    @NotNull
    private Long serviceId;
    @NotNull
    private List<Long> ids;
}
