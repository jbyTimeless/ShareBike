package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.FileUploadCmd;
import com.xyy.ebike.management.api.dto.StreamFileCmd;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;

import javax.validation.Valid;

/**
 * 文件操作
 *
 * @author wxd
 * @date 2021-11-01 19:59
 */
@FeignClient(name = "ebike-management", contextId = "fileUpload")
public interface FileApi {

    /**
     * 文件上传
     *
     * @param fileUploadCmd 入参
     * @return URL
     */
    @PostMapping(value = "file/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<String> upload(@Valid FileUploadCmd fileUploadCmd);

    /**
     * 异步上传，会生成任务
     *
     * @param fileUploadCmd 入参
     * @return URL
     */
    @PostMapping(value = "file/upload/async", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<Long> uploadAsync(@Valid FileUploadCmd fileUploadCmd);

    /**
     * 异步上传流文件
     * @param cmd
     * @return
     */
    @PostMapping("file/uploadStream/async")
    Result<Long> uploadStreamAsync(StreamFileCmd cmd);
}
