package com.xyy.ebike.management.api.clientobject;



import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/2 17:15
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RoleTemplateCO extends BaseCo{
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
