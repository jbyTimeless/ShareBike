package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.xyy.ebike.management.common.enums.TenantTypeEnum;
import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/12/4 22:30
 */
@Data
@TableName("t_tenant")
public class Tenant extends BaseDO {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 租户类别（1 共享总部 11 共享分部-显示 12 共享分部-隐藏 2 租车总部 21 租车分部）
     * {@link TenantTypeEnum}
     */
    private Integer type;

    private String companyName;

    private String tenantName;

    /**
     * 别名
     */
    private String alias;
    /**
     * 小程序名称
     */
    private String appletName;

    /**
     * 公司地址
     */
    private String companyAddress;
    private String domain;

    private String logo;

    private String slogan;

    private String copyright;

    private String icp;

    private String username;

    private String phone;

    private String email;

    private String country;

    private String province;

    private String settingJson;


}
