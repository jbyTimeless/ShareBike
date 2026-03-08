package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * @author wxd
 * @date 2023-01-05 13:36
 */
@Data
public class ClientUserRepairCmd extends Command {

    private Long id;

    @NotBlank
    private String carModel;

    private List<Long> repairIds;
}
