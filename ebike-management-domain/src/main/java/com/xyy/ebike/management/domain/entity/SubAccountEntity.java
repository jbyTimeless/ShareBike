package com.xyy.ebike.management.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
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
public class SubAccountEntity {

    private Long id;

    /**
     * 租户id
     */
    private String agentId;

    /**
     * 登录号(手机号)
     */
    private String loginNo;

    /**
     * 姓名
     */
    private String name;

    /**
     * 企业名
     */
    private String enterpriseName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 申请解绑标记:1-已申请,0-未申请
     */
    private Integer applyUnBindCardFlag;
}
