package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import java.util.List;

/**
 * @Description 平台端有编码配件批量入库导入后失败编号和原因
 * @Author 余孛
 * @Date 2022/5/25 9:34
 */
@Data
public class StorageComponentFailureDTO extends Command {

    List<StorageExcelFailureDTO> failureList;
}
