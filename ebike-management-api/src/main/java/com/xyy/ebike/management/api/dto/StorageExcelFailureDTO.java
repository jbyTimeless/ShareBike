package com.xyy.ebike.management.api.dto;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

/**
 * @Description 平台端有编码配件批量入库导入后失败编号和原因
 * @Author 余孛
 * @Date 2022/5/25 9:37
 */
@Data
public class StorageExcelFailureDTO {

    /**
     * 失败编号
     */
    @Excel(name = "失败编号", orderNum = "1", width = 20)
    private String failureComponentNo;

    /**
     * 失败原因
     */
    @Excel(name = "失败原因", orderNum = "2",width = 20)
    private String failureReason;
}
