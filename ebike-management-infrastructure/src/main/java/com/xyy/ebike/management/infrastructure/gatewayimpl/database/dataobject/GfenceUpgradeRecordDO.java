package com.xyy.ebike.management.infrastructure.gatewayimpl.database.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 内置围栏升级记录
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_management_gfence_upgrade_record")
public class GfenceUpgradeRecordDO extends BaseDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String imei;

    /**
     * 是否发送过升级命令 下行状态 0 未发送 1 发送成功 2 发送失败 3已取消
     */
    private Integer sendCmdStatus;

    /**
     * 上行升级状态 0 未返回 1：失败 2：成功
     */
    private Integer status;

    /**
     * 升级配置记录id
     */
    private Long configId;

    /**
     * 设备内置围栏版本号
     */
    private Long gfenceVersion;

    /**
     * 任务id
     */
    private String jobId;


}
