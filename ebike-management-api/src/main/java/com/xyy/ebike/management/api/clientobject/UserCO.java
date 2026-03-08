package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * @author chenll
 * @description
 * @createTime 2021/11/2 11:43
 */
@Data
@Accessors(chain = true)
public class UserCO extends BaseCo {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long id;

    /**
     * 用户名称
     */
    private String name;

    /**
     * 用户手机号
     */
    private String phone;

    /**
     * 用户手机号
     */
    private String email;

    /**
     * 用户密码
     */
    private String password;

    /**
     * 职业
     */
    private String profession;

    /**
     * 用户标识
     */
    private String pin;

    /**
     * 设备授权（0否 1是）
     */
    private Boolean izDevice;

    /**
     * 角色名称
     */
    private String roleName;

    private Long roleId;

    private String tenantName;

    /**
     * 角色状态（1正常 0停用）
     */
    private Boolean status;

    /**
     * 用户角色
     */
    Collection<String> authorities;

    /**
     * 权限code
     */
    private Set<String> codes;

    /**
     * 挪车参数
     */
    private MoveCarConfigCo moveCarConfigCo;

    /**
     * 换电视图
     */
    private ChangeBatteryConfigCo changeBatteryConfigCo;

    /**
     * 首页权限code
     */
    private List<String> tabCodes;

    private Set<String> saasCode;

    /**
     * 平台常用菜单
     */
    private List<String> saasNavCodes;

    /**
     * 商家端常用菜单
     */
    private List<String> toolNavCodes;

    /**
     * 是否管理员
     */
    private Boolean izRoot;

    /**
     * 最后编辑人
     */
    private String updateName;

    private LocalDateTime lastLogin;

    private int displayCarPercent = 100;

    private Boolean hasPassword;

    public Boolean getIzRoot(){
        if(null == izRoot){
            izRoot = false;
        }
        return izRoot;
    }

    public void setName(String name){
        this.name = name.trim();
    }

    public String getName(String name){
        return name.trim();
    }

}
