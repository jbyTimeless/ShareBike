package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;


import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.InputStream;

/**
 * 文件上传入参
 *
 * @author wxd
 * @date 2021-11-01 20:00
 */
@Data
public class FileUploadCmd {

    /**
     * billRecordId, 上传文件是， 如果id不为null, 则更新， id 为null 则新增
     */
    private Long id;
    /**
     * 文件流
     */
    private MultipartFile file;

    /**
     * 文件类型，组合成路径 兼容老版本
     */
    private String type;

    /**
     * 服务区ID 异步上传使用
     */
    private Long serviceId;

    /**
     * 导出类型 异步上传使用
     */
    private Integer fileType;

    @NotBlank
    private String tenantId;
    private String traceId;
    @NotBlank
    private String pin;
    private String ip;
    private String source;
    private boolean stressTesting;


}
