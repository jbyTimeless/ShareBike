package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author wxd
 * @date 2022-07-25 08:55
 */
@Data
@Accessors(chain = true)
@TableName("sub_account_manage")
public class SubAccountDO {

    private Long id;

    /**
     * 租户id
     */
    @TableField("agentId")
    private String agentId;

    /**
     * 登录号(手机号)
     */
    @TableField("loginNo")
    private String loginNo;

    /**
     * 姓名
     */
    private String name;

    /**
     * 企业名
     */
    @TableField("enterpriseName")
    private String enterpriseName;

    /**
     * 创建时间
     */
    @TableField("createTime")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("updateTime")
    private LocalDateTime updateTime;

    /**
     * 申请解绑标记:1-已申请,0-未申请
     */
    @TableField("applyUnBindCardFlag")
    private Integer applyUnBindCardFlag;
}
