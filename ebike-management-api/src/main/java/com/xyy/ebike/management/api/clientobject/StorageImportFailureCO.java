package com.xyy.ebike.management.api.clientobject;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

/**
 * @Description 平台端有编码配件批量入库导入后失败编号和原因
 * @Author 余孛
 * @Date 2022/5/23 10:24
 */
@Data
public class StorageImportFailureCO{

    /**
     * 失败编号
     */
    private String failureComponentNo;

    /**
     * 失败原因
     */
    private String failureReason;
}
