package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2023/1/9 17:50
 */
@Data
public class CheckCarListInServiceIdCmd extends Command {

    @NotNull
    private List<String> carIdList;

    @NotNull
    private Long serviceId;

}
