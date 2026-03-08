package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.annotation.TableName;
import com.xyy.ebike.management.common.utils.StringUtils;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.ArrayList;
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
@TableName("t_management_home_page_role")
public class HomePageRoleDO extends BaseDO {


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
    private String tabCodeList;

    public Integer getTabNum() {
        return getList().size();
    }

    public List<String> getList() {
        if (StringUtils.isBlank(tabCodeList)) {
            return new ArrayList<>();
        }
        return JSON.parseArray(tabCodeList, String.class);
    }
}