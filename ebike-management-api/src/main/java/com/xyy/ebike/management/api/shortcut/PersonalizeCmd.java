package com.xyy.ebike.management.api.shortcut;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/12/21 15:49
 */
@Data
public class PersonalizeCmd extends Command {

    @NotNull(groups = {PersonalizeCmd.Add.class, PersonalizeCmd.Get.class})
    private Long serviceId;

    @NotNull(groups = {PersonalizeCmd.Add.class})
    private String codes;

    @NotNull(groups = {PersonalizeCmd.Add.class, PersonalizeCmd.Get.class})
    private Integer type;

    public interface Add{};

    public interface Get{};

}
