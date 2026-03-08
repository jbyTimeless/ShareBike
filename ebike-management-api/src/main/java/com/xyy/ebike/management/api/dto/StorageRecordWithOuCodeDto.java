package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import java.time.LocalDateTime;


/**
 * @Description 无编码配件批量出入库操作
 * @Author 余孛
 * @Date 2022/4/27 21:26
 */
@Data
public class StorageRecordWithOuCodeDto extends Command {

    /**
     * 配件名称
     */
    private String componentName;

    /**
     * 配件类型 1-电池 2-其他 3-RFID
     */
    private Integer componentClassify;
    /**
     * 出入库类型 1-领用出库 2-归还入库
     */
    private Integer operationType;
    /**
     * 操作数量
     */
    private Integer operationNum;

    /**
     * 领用人
     */
    private String receiver;

    /**
     * 操作人
     */
    private String operator;
}
