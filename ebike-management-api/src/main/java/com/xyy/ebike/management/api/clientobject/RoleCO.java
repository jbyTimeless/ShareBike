package com.xyy.ebike.management.api.clientobject;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
public class RoleCO extends BaseCo {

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
     * 首页权限数量
     */
    private Integer tabNum;
    /**
     * 服务区名
     */
    private String serviceName;
    /**
     * 角色菜单权限
     */
    private List<String> perms;
    /**
     * 首页权限code
     */
    private List<String> tabCodeList;

    private Integer type;

    private int carCount;

    private String recordName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime recordTime;

    /**
     * 最后编辑人
     */
    private String updateName;

}
