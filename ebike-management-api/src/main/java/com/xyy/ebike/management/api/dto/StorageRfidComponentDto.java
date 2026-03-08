package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;


/**
 * @Description 批量添加库存配件RFID信息请求参数
 * @Author 余孛
 * @Date 2022/4/27 17:27
 */
@Data
public class StorageRfidComponentDto extends Command {


    @NotBlank
    private Long fenceNo;

    @NotBlank
    private String rfidNo;





}
