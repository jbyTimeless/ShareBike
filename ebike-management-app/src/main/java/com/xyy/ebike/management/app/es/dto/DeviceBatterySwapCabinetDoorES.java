package com.xyy.ebike.management.app.es.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.IndexName;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.annotation.rely.IdType;

import java.time.LocalDateTime;

/**
 * @auther YIN SHENGLONG
 * @date 2025/7/28
 */
@Data
@IndexName("t_management_device_batteryswapcabinet_door")
public class DeviceBatterySwapCabinetDoorES {

    @IndexId(type = IdType.UUID)
    private String id;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String devId;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer doorId;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String txnNo;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer doorSta;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batChgSta;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String batSn;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batVoltage;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batCurrent;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batSoc;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batSoh;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batSerialNum;

    @IndexField(fieldType = FieldType.TEXT)
    private String batSingleVoltage;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer doorTemperature;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batMosTemp;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batTemp;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batPackTemp;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batChgDuration;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer doorEnable;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batError;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batAlarm;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer chargerSta;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer doorError;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer ptcSta;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batRequestVoltage;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String unitFwVer;

    @IndexField(
            fieldType = FieldType.DATE,
            dateFormat = "yyyy-MM-dd'T'HH:mm:ss"
    )
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @IndexField(
            fieldType = FieldType.DATE,
            dateFormat = "yyyy-MM-dd'T'HH:mm:ss"
    )
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
