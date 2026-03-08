package com.xyy.ebike.management.api.dataobject;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("t_management_device_battery_cell_voltage")
public class DeviceBatteryCellVoltageDO {

    @TableId(type = IdType.AUTO)
    private Integer id;

    @TableField(value = "dev_id")
    private String devId;

    @TableField(value = "cell_name")
    private String cellName;

    @TableField(value = "cell_voltage")
    private String cellVoltage;

    @TableField(value = "txn_no")
    private Long txnNo;
}
