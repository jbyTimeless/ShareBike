package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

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
public class HomePageRoleCO extends BaseCo {


    /**
     * 主键ID
     */
    private Long id;

    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 权限code列表
     */
    private List<String> tabCodeList;

}