package com.xyy.ebike.management.common.enums;

import java.util.Arrays;
import java.util.List;

/**
 * 租户类别
 *
 * @createTime 2021年09月08日 11:00:00
 */
public enum TenantTypeEnum {
    SHARE_ADMIN(1, "共享总部"),
    SHARE_SUB_SHOW(11, "共享分部-显示"),
    SHARE_SUB_HIDE(12, "共享分部-隐藏"),
    RENT_ADMIN(2, "租车总部"),
    RENT_SUB_SHOW(21, "租车分部"),
    ;
    private Integer code;
    private String msg;

    TenantTypeEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    // 所有共享租户
    public static List<Integer> allShareTenant() {
        return Arrays.asList(SHARE_ADMIN.getCode(), SHARE_SUB_SHOW.getCode(), SHARE_SUB_HIDE.getCode());
    }
}
