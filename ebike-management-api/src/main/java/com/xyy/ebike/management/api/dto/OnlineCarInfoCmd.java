package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author guochaojun
 * @Description: 切車並上架
 * @date 2022/8/25
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class OnlineCarInfoCmd extends Command {

    @NotEmpty
    private List<String> carIds;

    @NotNull
    private Long serviceId;

    @NotEmpty
    private String nodeUrl;

}
