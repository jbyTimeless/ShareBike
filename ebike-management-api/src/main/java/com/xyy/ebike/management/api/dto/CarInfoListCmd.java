package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author wxd
 * @date 2021-11-30 14:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CarInfoListCmd extends Command {

    @NotEmpty
    private List<CarInfoCmd> carInfos;

    @NotNull(groups = {UpdateGroup.class})
    private Long serviceId;

    private Long roleId;

    private Double lng;

    private Double lat;
}
