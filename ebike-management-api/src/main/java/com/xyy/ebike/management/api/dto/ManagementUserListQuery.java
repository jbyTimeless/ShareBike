package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

/**
 * @Description 查询所有用户列表接口
 * @Author 余孛
 * @Date 2022/5/9 10:11
 */
@Data
public class ManagementUserListQuery extends Command {


    /**
     * 角色状态（1正常 0停用）
     */
    private Boolean status;

    private Long serviceId;
}
