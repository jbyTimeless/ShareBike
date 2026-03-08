package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName MenuPermsCmd.java
 * @Description
 * @createTime 2022年01月14日 14:03:00
 */
@Data
public class MenuPermsCmd extends Command {
    /**
     * 权限code列表
     */
    @NotEmpty
    private List<String> perms;
}
