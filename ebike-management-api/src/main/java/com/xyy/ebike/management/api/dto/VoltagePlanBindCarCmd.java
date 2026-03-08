package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;


import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 车辆绑定电压方案
 *
 * @author wxd
 * @date 2021-10-29
 */
@Data
public class VoltagePlanBindCarCmd extends Command {

    /**
     * 电压方案ID
     */
    @NotNull
    private Long id;

    /**
     * 车辆编号文件
     */
    @NotEmpty
    private String[] carIds;
}