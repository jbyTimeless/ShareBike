package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 商家端首页视图权限
 *
 * @author wxd
 * @date 2021-11-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class HomePageRoleEntity extends BaseEntity {


    /**
     * 主键ID
     */
    private Long id;

    /**
     * 角色ID
     */
    @NotNull
    private Long roleId;

    /**
     * 权限code列表
     */
    @NotEmpty
    private List<String> tabCodeList;

}