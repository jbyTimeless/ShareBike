package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 电池型号
 *
 * @author wxd
 * @date 2021年10月27日13:53:35
 */
@Data
public class BatteryCmd extends Command {

    private static final long serialVersionUID = 1L;

    /**
     * 电池型号
     */
    @NotBlank
    private String name;

    /**
     * 表格文件
     */
    @NotNull
    private MultipartFile file;

}