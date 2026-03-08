package com.xyy.ebike.management.app.es.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.IndexName;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.annotation.rely.IdType; // 修正包路径
import org.dromara.easyes.annotation.rely.Analyzer; // 修正包路径

import java.time.LocalDateTime;

@Data
@IndexName(value = "t_management_device_batteryswapcabinet_remoteresult")
public class BatterySwapCabinetRemoteResultES {

    @IndexId(type = IdType.UUID)
    private String id;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String devId;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer doorId;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String controlId;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String userId;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer result;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String value;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String batteryId;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer spec;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String returnDoorId;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String returnBatSn;

    @IndexField(fieldType = FieldType.INTEGER)
    private Integer takeDoorId;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String takeBatSn;

    @IndexField(fieldType = FieldType.LONG)
    private Long elTime;

    @IndexField(
            fieldType = FieldType.TEXT,
            analyzer = Analyzer.IK_MAX_WORD,
            searchAnalyzer = Analyzer.IK_SMART
    )
    private String log;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String txnNo;

    @IndexField(fieldType = FieldType.KEYWORD)
    private String op;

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