package com.xyy.ebike.management.domain.utils;

import cn.hutool.core.date.DateUtil;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.xyy.ebike.management.common.constant.ManagementMsgCode;
import com.xyy.ebike.management.common.enums.BillRecordStatusEnum;
import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.entity.BillRecordEntity;
import com.xyy.ebike.management.domain.entity.OssEntity;
import com.xyy.ebike.management.domain.gateway.BillRecordGateway;
import com.xyy.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * OSS文件管理
 *
 * @author wxd
 * @date 2021-10-13 13:44
 */
@Configuration
@Slf4j
@RefreshScope
public class OssFileUtils {

    /**
     * 间隔符号
     */
    private String SPLIT_MARK = "/";

    @Value("${aliyun.oss.endpoint}")
    private String endpoint;

    @Value("${aliyun.oss.accessKeyId}")
    private String accessKeyId;

    @Value("${aliyun.oss.accessKeySecret}")
    private String accessKeySecret;

    @Value("${aliyun.oss.bucketName}")
    private String bucketName;

    @Value("${aliyun.oss.key:exportFiles}")
    private String key;

    @Value("${aliyun.oss.url}")
    private String urlPrefix;

    @Resource
    private BillRecordGateway billRecordGateway;

    public String upload(OssEntity entity) {
        log.info("当前线程：{}", Thread.currentThread().getName());
        OSS ossClient;
        ossClient = null;
        int taskFlag = BillRecordStatusEnum.FAIL.getCode();
        String url = "";
        try {
            if (!checkFile(entity)) {
                throw new BizException(ManagementMsgCode.FILE_FORMAT_NOT_SUPPORT);
            }
            // 创建OSSClient实例。
            log.info("oss参数：endpoint：{}，accessKeyId：{}，accessKeySecret：{}", endpoint, accessKeyId, accessKeySecret);
            ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
            String objectName = getFilePath(entity);
            ossClient.putObject(bucketName, objectName, entity.getInputStream());
            Date expiration = new Date(System.currentTimeMillis() + 3600L * 1000 * 24 * 365 * 10);
            // 生成以GET方法访问的签名URL，访客可以直接通过浏览器访问相关内容。
            url = ossClient.generatePresignedUrl(bucketName, objectName, expiration).toString();
            if (StringUtils.isNotEmpty(urlPrefix)) {
                url = urlPrefix + SPLIT_MARK + objectName;
            }
            log.info("url->{}", url);
            ossClient.shutdown();
            taskFlag = BillRecordStatusEnum.SUCCESS.getCode();
            return url;
        } catch (BizException e) {
            log.error("文件格式错误：{}", entity.getFileName().substring(entity.getFileName().lastIndexOf(".") + 1));
            throw e;
        } catch (Exception e) {
            log.error("文件上传失败:", e);
            throw new BizException(ManagementMsgCode.FILE_EXPORT_ERROR);
        } finally {
            // 关闭OSSClient。
            if (ossClient != null) {
                ossClient.shutdown();
            }
            // 更新任务状态
            if (StringUtils.isNotNull(entity.getBillRecordId())) {
                BillRecordEntity billRecordEntity = new BillRecordEntity();
                billRecordEntity.setId(entity.getBillRecordId());
                billRecordEntity.setStatus(taskFlag);
                billRecordEntity.setUrl(url);
                billRecordEntity.setCompleteAt(LocalDateTime.now());
                billRecordGateway.update(billRecordEntity);
            }
        }
    }

    /**
     * 获取文件路径
     *
     * @param entity 入参
     * @return 路径
     */
    private String getFilePath(OssEntity entity) {
        String tenantId = StringUtils.isNotEmpty(entity.getTenantId()) ? entity.getTenantId() : "tenantId";
        String fileName = entity.getFileName();
        String getPathPrefix = StringUtils.isNotEmpty(entity.getPathPrefix()) ? entity.getPathPrefix() : "type";
        String today = DateUtil.format(new Date(), "yyyyMMdd");
        return key + SPLIT_MARK + tenantId + SPLIT_MARK + getPathPrefix + SPLIT_MARK + today + SPLIT_MARK + fileName;
    }

    @Value("${xyy.oss.fileType}")
    private List<String> fileType;

    private boolean checkFile(OssEntity entity) {
        String fileName = entity.getFileName();
        if (fileType != null) {
            return fileType.stream().anyMatch(name -> name.equalsIgnoreCase(fileName.substring(fileName.lastIndexOf(".") + 1)));
        }

        return false;
    }
}
