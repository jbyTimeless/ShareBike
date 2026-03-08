package com.xyy.ebike.management.api.dataobject;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@TableName("t_management_mainboard_cabinet_bind")
public class MainboardCabinetBindDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("cabinet_no")
    @NotBlank(groups = {CreateGroup.class, UpdateGroup.class})
    private String cabinetNo;

    @TableField("mainboard_id")
    @NotBlank(groups = {CreateGroup.class, UpdateGroup.class})
    private String mainboardId;

    @TableField("last_mainboard_id")
    private String lastMainboardId;

    @TableField("create_by")
    private String createBy;

    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField("update_by")
    private String updateBy;

    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    @JsonIgnore
    private LocalDateTime createDate;

    @TableField(exist = false)
    @JsonIgnore
    private LocalDateTime updateDate;
}
