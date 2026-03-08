package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/17/16:37
 * @Description: des
 */
@Data
@TableName("t_management_user_notice")
public class UserNoticeDO extends BaseDO{

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long noticeId;
}
