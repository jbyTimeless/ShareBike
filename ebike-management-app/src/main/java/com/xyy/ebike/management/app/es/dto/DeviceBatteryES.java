package com.xyy.ebike.management.app.es.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.IndexName;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.annotation.rely.IdType;
import org.dromara.easyes.annotation.rely.Analyzer;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@IndexName(value = "t_management_device_battery_record")
public class DeviceBatteryES {

    @IndexId(type = IdType.UUID)
    private String id;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String devId;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String txnNo;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String locationType;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal longitude;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal latitude;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String gsmCellInfo;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer gsmSignalStrength;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String batteryStatus;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal speedInfo;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal drivingMileage;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal totalVoltage;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal totalCurrent;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal soc;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal remainingCapacity;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batteryCellVoltageSeriesCount;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal powerTemperature;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal cellTemperature;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal ambientTemperature;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String batteryControl;

    @IndexField(fieldType = FieldType.BOOLEAN)
    private Boolean balanceFlag;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal totalDischarge;

    @IndexField(fieldType = FieldType.DOUBLE)
    private BigDecimal totalCharge;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer estimatedDischargeTime;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer cycleCount;

    @IndexField(fieldType = FieldType.BOOLEAN)
    private Boolean deviceReset;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer motionReportFrequency;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer staticReportFrequency;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer storageReportFrequency;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String configReportService;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String cabinetDoorId;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String swapCabinetDeviceId;

    @IndexField(fieldType = FieldType.BOOLEAN)
    private Boolean bmsSwitchCFetStatus;

    @IndexField(fieldType = FieldType.BOOLEAN)
    private Boolean bmsSwitchDFetStatus;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String bmsSwitchSetting;

    @IndexField(fieldType = FieldType.BOOLEAN)
    private Boolean batteryOffline;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String dtuFault;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String bmsFault;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String bmsAlarm;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String cellVoltage;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer batteryType;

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

    /**
     * 距离上一次保存的时间间隔 分钟
     */
    @IndexField(fieldType = FieldType.LONG)
    private Long minutesSinceLastSave;
}