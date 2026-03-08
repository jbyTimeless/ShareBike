package com.xyy.ebike.management.app.impl;

import com.xyy.common.utils.ConvertorHelper;
import com.xyy.ebike.management.api.dto.FileUploadCmd;
import com.xyy.ebike.management.api.dto.StreamFileCmd;
import com.xyy.ebike.management.app.FileService;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.domain.entity.FileEntity;
import com.xyy.ebike.management.domain.gateway.FileGateway;
import com.xyy.exception.BizException;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * 文件操作
 *
 * @author wxd
 * @date 2021-11-01 20:11
 */
@Service
@Slf4j
public class FileServiceImpl implements FileService {

    @Resource
    private FileGateway fileGateway;

    @JProfiler
    @Override
    public String upload(FileUploadCmd fileUploadCmd) {
        return fileGateway.upload(getFileEntity(fileUploadCmd));
    }

    @JProfiler
    @Override
    public Long uploadAsync(FileUploadCmd fileUploadCmd) {
        return fileGateway.uploadAsync(getFileEntity(fileUploadCmd));
    }

    @Override
    public Long uploadStreamAsync(StreamFileCmd cmd) {
        return fileGateway.uploadAsync(ConvertorHelper.copyProperties(cmd,FileEntity.class));
    }

    private FileEntity getFileEntity(FileUploadCmd cmd) {
        FileEntity entity = new FileEntity();
        MultipartFile file = cmd.getFile();
        entity.setName(file.getOriginalFilename());
        entity.setType(cmd.getType());
        entity.setServiceId(cmd.getServiceId());
        entity.setFileType(cmd.getFileType());
        entity.setId(cmd.getId());
        InputStream is;
        try {
            is = new ByteArrayInputStream(file.getBytes());
        } catch (IOException e) {
            log.error("文件：{} 转换输入流失败", file.getOriginalFilename());
            throw new BizException(ManagementMsgCode.FILE_PARSE_ERROR);
        }
        entity.setInputStream(is);
        return entity;
    }
}
