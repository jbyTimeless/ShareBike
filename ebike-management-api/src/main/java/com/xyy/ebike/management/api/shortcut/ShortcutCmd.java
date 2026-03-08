package com.xyy.ebike.management.api.shortcut;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/19/14:01
 * @Description: des
 */
@Data
public class ShortcutCmd extends Command {

    @NotNull(groups = {Add.class, Get.class})
    private Long serviceId;

    @NotNull(groups = {Add.class})
    private List<String> codes;

    public interface Add{};

    public interface Get{};
}