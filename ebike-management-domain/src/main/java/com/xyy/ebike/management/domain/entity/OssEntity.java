package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.InputStream;

/**
 * OSS文件上传
 *
 * @author wxd
 * @date 2021-12-20 14:46
 */
@Data
@Accessors(chain = true)
public class OssEntity {

    private InputStream inputStream;

    private String fileName;

    private String pathPrefix;

    private String tenantId;

    private Long billRecordId;
}
