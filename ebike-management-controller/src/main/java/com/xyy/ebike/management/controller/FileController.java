package com.xyy.ebike.management.controller;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.CommandContext;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.FileApi;
import com.xyy.ebike.management.api.dto.FileUploadCmd;
import com.xyy.ebike.management.api.dto.StreamFileCmd;
import com.xyy.ebike.management.app.FileService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.exception.BizException;


import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 文件操作
 *
 * @author wxd
 * @date 2021-11-01 20:06
 */
@RestController
@Slf4j
public class FileController implements FileApi {

    @Resource
    private FileService fileService;

    @JProfiler
    @Override
    public Result<String> upload(FileUploadCmd fileUploadCmd) {
        if (fileUploadCmd.getFile().isEmpty()) {
            throw new BizException(ManagementMsgCode.FILE_NOT_EMPTY);
        }
        CommandContextHolder.setCommandContext(ConvertorHelper.copyProperties(fileUploadCmd, CommandContext.class));
        return ResultHelper.success(fileService.upload(fileUploadCmd));
    }

    @JProfiler
    @Override
    public Result<Long> uploadAsync(FileUploadCmd fileUploadCmd) {
        if (fileUploadCmd.getFile().isEmpty()) {
            throw new BizException(ManagementMsgCode.FILE_NOT_EMPTY);
        }
        CommandContextHolder.setCommandContext(ConvertorHelper.copyProperties(fileUploadCmd, CommandContext.class));
        return ResultHelper.success(fileService.uploadAsync(fileUploadCmd));
    }

    @JProfiler
    @Override
    public Result<Long> uploadStreamAsync(StreamFileCmd cmd) {
        return ResultHelper.success(fileService.uploadStreamAsync(cmd));
    }

}
