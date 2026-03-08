package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/19/11:10
 * @Description: des
 */
@Data
@TableName("t_management_user_service_shortcut")
public class UserShortcutDO extends BaseDO{

    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long serviceId;

    private String codes;

    /**
     * 0：快捷入口 1：运营地图
     */
    private Integer type;
}
