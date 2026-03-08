package com.xyy.ebike.management.domain.entity;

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
public class AccountEntity implements Serializable {

    private Long id;

    private String loginNo;

    private String tenantName;

    /**
     * 开户类型:0-个人,1-企业,2-个体
     */
    private Integer accountType;

    /**
     * 客户账户号
     */
    private String contractNo;

    /**
     * 绑卡结果标识:true-成功 false-失败
     */
    private String bindCardFlag;

    /**
     * 客户姓名
     */
    private String customerName;

    /**
     * 申请编号
     */
    private String applyNo;

    private String email;

    private String mobile;

    /**
     * 打款验证结果:true-成功 false-失败
     */
    private String authFlag;

    /**
     * 开户状态:0-申请开户,1-上传资料,2-成功,3-失败
     */
    private Integer status;

    /**
     * 银行卡号
     */
    private String cardNo;

    /**
     * 身份证号
     */
    private String idNo;

    /**
     * 0-对私卡；1-对公卡
     */
    private Integer bindCardType;

    /**
     * 银行预留手机号
     */
    private String bankMobile;

    /**
     * 是否委托授权扣款:1-是,0-否
     */
    private Integer entrustFlag;

    private String agentId;

    /**
     * 账号等级:0-主账号,1-子账号
     */
    private Integer accountLevel;

    private String name;

    /**
     * 配置初始生效时间
     */
    private LocalDateTime workTime;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /**
     * 账户类型:0-个人,1-企业,2-个体
     */
    private Integer loginType;

}
