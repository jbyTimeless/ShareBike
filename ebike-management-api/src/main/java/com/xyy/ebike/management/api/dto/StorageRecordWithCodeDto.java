package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import java.util.List;


/**
 * @Description 有编码配件出入库操作
 * @Author 余孛
 * @Date 2022/4/27 21:17
 */
@Data
public class StorageRecordWithCodeDto extends Command {

    /**
     * 有编码配件出入库详细信息
     */
    private List<StorageRecordDetailDTO> detailDTOList;

    /**
     * 出入库类型 1-领用出库 2-归还入库
     */
    private Integer operationType;

    /**
     * 领用人
     */
    private String receiver;

    /**
     * 操作人
     */
    private String operator;
}
