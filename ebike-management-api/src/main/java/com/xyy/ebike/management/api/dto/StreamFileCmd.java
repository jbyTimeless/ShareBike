package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import java.io.InputStream;

/**
 * 文件操作
 *
 * @author wxd
 * @date 2021-11-02 13:50
 */
@Data
public class StreamFileCmd extends Command {

    /**
     * bill record 表的Id
     */
    private Long id;

    /**
     * 文件名称
     */
    private String name;

    /**
     * 输入流
     */
    private InputStream inputStream;

    private String type;

    /**
     * 服务区ID 异步上传使用
     */
    private Long serviceId;

    /**
     * 文件类型 异步上传使用
     */
    private Integer fileType;
}
