package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.dto.FileUploadCmd;
import com.xyy.ebike.management.api.dto.StreamFileCmd;

/**
 * 文件操作
 *
 * @author wxd
 * @date 2021-11-01 20:10
 */
public interface FileService {

    /**
     * 文件上传
     *
     * @param fileUploadCmd 文件流
     * @return URL
     */
    String upload(FileUploadCmd fileUploadCmd);

    /**
     * 异步上传
     *
     * @param fileUploadCmd 入参
     * @return 结果
     */
    Long uploadAsync(FileUploadCmd fileUploadCmd);

    /**
     * 异步上传流文件
     * @param cmd
     * @return
     */
    Long uploadStreamAsync(StreamFileCmd cmd);
}
