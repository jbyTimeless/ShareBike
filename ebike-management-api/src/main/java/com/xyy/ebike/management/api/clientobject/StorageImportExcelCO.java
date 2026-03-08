package com.xyy.ebike.management.api.clientobject;

import lombok.Data;

import java.util.List;

/**
 * @Description 平台端有编码配件批量入库导入后返回结果
 * @Author 余孛
 * @Date 2022/5/23 10:00
 */
@Data
public class StorageImportExcelCO{


    /**
     * 导入成功条数
     */
    private Integer successCount;


    /**
     *导入失败条数
     */
    private Integer failureCount;


    /**
     * 平台端有编码配件批量入库导入后失败编号和原因
     */
    private List<StorageImportFailureCO> failureList;
}
