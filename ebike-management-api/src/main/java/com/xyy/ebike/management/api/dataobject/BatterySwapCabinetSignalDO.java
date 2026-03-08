package com.xyy.ebike.management.api.dataobject;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("t_management_batteryswapcabinet_signal_mapper")
public class BatterySwapCabinetSignalDO {

    @TableId(value = "signal_id")
    private String signalId;
    @TableField(value = "field")
    private String field;
}
