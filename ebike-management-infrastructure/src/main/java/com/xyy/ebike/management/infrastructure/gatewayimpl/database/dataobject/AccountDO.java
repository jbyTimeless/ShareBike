package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * baofu账户
 *
 * @author chenll
 * @since 2021-09-08
 */
@Data
@Accessors(chain = true)
@TableName("account")
public class AccountDO implements Serializable {

    private Long id;


    @TableField("loginNo")
    private String loginNo;

    @TableField("tenantName")
    private String tenantName;

    /**
     * 开户类型:0-个人,1-企业,2-个体
     */
    @TableField("accountType")
    private Integer accountType;

    /**
     * 客户账户号
     */
    @TableField("contractNo")
    private String contractNo;

    /**
     * 绑卡结果标识:true-成功 false-失败
     */
    @TableField("bindCardFlag")
    private String bindCardFlag;

    /**
     * 客户姓名
     */
    @TableField("customerName")
    private String customerName;

    /**
     * 申请编号
     */
    @TableField("applyNo")
    private String applyNo;

    @TableField("email")
    private String email;

    @TableField("mobile")
    private String mobile;

    /**
     * 打款验证结果:true-成功 false-失败
     */
    @TableField("authFlag")
    private String authFlag;

    /**
     * 开户状态:0-申请开户,1-上传资料,2-成功,3-失败
     */
    @TableField("status")
    private Integer status;

    /**
     * 银行卡号
     */
    @TableField("cardNo")
    private String cardNo;

    /**
     * 身份证号
     */
    @TableField("idNo")
    private String idNo;

    /**
     * 0-对私卡；1-对公卡
     */
    @TableField("bindCardType")
    private Integer bindCardType;

    /**
     * 银行预留手机号
     */
    @TableField("bankMobile")
    private String bankMobile;

    /**
     * 是否委托授权扣款:1-是,0-否
     */
    @TableField("entrustFlag")
    private Integer entrustFlag;

    @TableField("agentId")
    private String agentId;

    /**
     * 账号等级:0-主账号,1-子账号
     */
    @TableField("accountLevel")
    private Integer accountLevel;

    @TableField("name")
    private String name;

    @TableField("izSaas")
    private Integer izSaas;

    /**
     * 配置初始生效时间
     */
    @TableField("workTime")
    private LocalDateTime workTime;

    @TableField("createTime")
    private LocalDateTime createTime;

    @TableField("updateTime")
    private LocalDateTime updateTime;

    /**
     * 账户类型:0-个人,1-企业,2-个体
     */
    @TableField("loginType")
    private Integer loginType;

}
