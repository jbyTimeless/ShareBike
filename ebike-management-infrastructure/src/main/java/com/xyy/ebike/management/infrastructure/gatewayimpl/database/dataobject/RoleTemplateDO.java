package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 角色模板表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_role_template")
public class RoleTemplateDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 角色ID
     */
    private Long id;

    /**
     * 角色名称
     */
    private String name;

    /**
     * 角色权限字符串
     */
    private String key;

    /**
     * 显示顺序
     */
    private Integer sort;

    /**
     * 角色状态（1正常 0停用）
     */
    private Boolean status;

    /**
     * 备注
     */
    private String remark;


}
