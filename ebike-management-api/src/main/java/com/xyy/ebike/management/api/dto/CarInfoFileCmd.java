package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 车辆导入导出文件参数
 *
 * @author wxd
 * @date 2021-11-11 11:25
 */
@Data
public class CarInfoFileCmd extends Command {

    /**
     * 文件参数
     */
    @NotEmpty
    private MultipartFile file;

    /**
     * 服务区ID
     */
    @NotNull(groups = {UpdateGroup.class})
    private Long serviceId;
}
