package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

/**
 * 用户角色入参
 *
 * @author wxd
 * @date 2021-12-21 15:15
 */
@Data
public class UserSourceCmd extends Command {

    private Long roleId;

    private Long userId;
}
