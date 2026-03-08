package com.xyy.ebike.management.domain.gateway;

import com.xyy.ebike.management.domain.entity.FileEntity;

/**
 * 文件操作
 *
 * @author wxd
 * @date 2021-11-02 13:48
 */
public interface FileGateway {
    /**
     * 文件上传
     *
     * @param fileEntity 入参
     * @return 返回
     */
    String upload(FileEntity fileEntity);

    /**
     * 异步文件上传
     *
     * @param fileEntity 入参
     * @return 返回
     */
    Long uploadAsync(FileEntity fileEntity);
}
