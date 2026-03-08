package com.xyy.ebike.management.infrastructure.gatewayimpl;

import com.xyy.common.utils.CommandContextHolder;
import com.xyy.ebike.management.common.enums.BillRecordStatusEnum;
import com.xyy.ebike.management.common.enums.BillRecordTypeEnum;
import com.xyy.ebike.management.common.manager.AsyncManager;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.BillRecordEntity;
import com.xyy.ebike.management.domain.entity.FileEntity;
import com.xyy.ebike.management.domain.entity.OssEntity;
import com.xyy.ebike.management.domain.factory.AsyncFactory;
import com.xyy.ebike.management.domain.gateway.BillRecordGateway;
import com.xyy.ebike.management.domain.gateway.FileGateway;
import com.xyy.ebike.management.domain.utils.OssFileUtils;
import com.xyy.profile.annotation.JProfiler;
import com.xyy.starter.operationlog.annotation.OptLog;
import com.xyy.starter.operationlog.constant.OperationTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.UUID;

/**
 * OSS文件上传
 *
 * @author wxd
 * @date 2021-11-02 13:54
 */
@Service
@Slf4j
public class OssFileGatewayImpl implements FileGateway {

    @Resource
    private OssFileUtils ossFileUtils;

    @Resource
    private BillRecordGateway billRecordGateway;

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.OSS_FILE_UPLOAD)
    public String upload(FileEntity fileEntity) {
        // 生成文件名称
        String name = fileEntity.getName();
        String fileName = UUID.randomUUID() + name.substring(name.lastIndexOf("."));
        OssEntity ossEntity = new OssEntity().setInputStream(fileEntity.getInputStream())
                .setFileName(fileName).setPathPrefix(fileEntity.getType())
                .setTenantId(CommandContextHolder.getCommandContext().getTenantId()).setBillRecordId(null);
        return ossFileUtils.upload(ossEntity);
    }

    @JProfiler
    @Override
    @OptLog(businessType = OperationTypeEnum.OSS_FILE_UPLOAD_ASYNC)
    public Long uploadAsync(FileEntity fileEntity) {
        // 新增导出任务记录
        BillRecordEntity billRecordEntity = new BillRecordEntity(fileEntity.getName(), BillRecordStatusEnum.DOING.getCode(),
                StringUtils.isNull(fileEntity.getFileType()) ? BillRecordTypeEnum.DEFUALT.getCode() : fileEntity.getFileType()
                , fileEntity.getServiceId());
        if(fileEntity.getId() != null){
            billRecordEntity.setId(fileEntity.getId());
        }else {
            billRecordEntity = billRecordGateway.add(billRecordEntity);
        }
        AsyncManager.me().execute(AsyncFactory.fileUpload(fileEntity, CommandContextHolder.getCommandContext(), billRecordEntity.getId()));
        return billRecordEntity.getId();
    }
}
