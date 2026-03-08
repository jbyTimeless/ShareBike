package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;


import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * @author chenll
 * @description
 * @createTime 2021/11/2 11:43
 */
@Data
public class UserCmd extends Command {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @NotNull(groups = {QueryGroup.class, UpdateGroup.class, DeleteGroup.class})
    private Long id;

    /**
     * 用户名称
     */
    @NotBlank(groups = {CreateGroup.class, UpdateGroup.class})
    private String name;

    /**
     * 用户手机号
     */
    @NotBlank(groups = {CreateGroup.class, UpdateGroup.class})
    private String phone;

    /**
     * 职业
     */
    private String profession;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 用户手机号
     */
    private String pin;

    /**
     * 角色状态（1正常 0停用）
     */
    private Boolean status;

    /**
     * 备注
     */
    private String remark;

    private String[] pins;

    @NotEmpty(groups = {CreateGroup.class})
    private Long[] roleIds;

    /**
     * 是否管理员
     */
    private Boolean izRoot;

    public void setName(String name){
        if(StringUtils.isNotEmpty(name)){
            this.name = name.trim();
        }else{
            this.name = name;
        }
    }

    public String getName(){
        if(StringUtils.isNotEmpty(this.name)){
            return name.trim();
        }else{
            return name;
        }
    }

}
