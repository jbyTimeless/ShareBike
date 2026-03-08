package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/11/16 11:12
 */
@Data
public class CarTagBatchCmd extends Command {

    @NotNull
    private List<Integer> typeIds;

    private Boolean izEnable;
}
