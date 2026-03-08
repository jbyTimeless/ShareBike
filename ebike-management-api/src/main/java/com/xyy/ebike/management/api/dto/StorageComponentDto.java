package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.CreateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;


/**
 * @Description 批量添加库存配件信息请求参数
 * @Author 余孛
 * @Date 2022/4/27 17:27
 */
@Data
public class StorageComponentDto extends Command {

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 配件名称
     */
    @NotBlank(groups = {CreateGroup.class})
    private String componentName;

    /**
     * 配件类型 1-电池 2-其他 3-RFID
     */
    private Integer componentClassify;

    /**
     * 入库数量
     */
    private Integer storageQuantity;

    /**
     * 配件编号集合
     */
   private List<String> componentNoList;

    /**
     * rfid 编号集合
     */
   private List<StorageRfidComponentDto> rfidComponentDtoList;

}
