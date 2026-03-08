package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 角色表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-11-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class RoleEntity extends BaseEntity {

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
    private String role;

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

    /**
     * 所属分部
     */
    private String tenantName;

    /**
     * 当前成员数
     */
    private Integer memberNum;

    /**
     * 菜单ID数组
     */
    private Long[] menuIds;

    /**
     * 服务区ID
     */
    private Long[] serviceIds;

    private Integer tabNum;

    private String serviceName;

    private List<String> perms;
    /**
     * 首页权限code
     */
    private List<String> tabCodeList;

    private Integer type;

    private int carCount;

    private String recordName;

    private LocalDateTime recordTime;

    private String subTenantId;
}
