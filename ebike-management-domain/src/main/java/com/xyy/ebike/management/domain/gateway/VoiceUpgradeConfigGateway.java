package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.VoiceUpgradeConfigEntity;

import java.util.List;
/**
 * @author ljq
 */
public interface VoiceUpgradeConfigGateway {

    /**
     * 根据id 查询语音升级配置表
     * @param configId
     * @return
     */
    VoiceUpgradeConfigEntity getConfigById(Long configId);

    List<VoiceUpgradeConfigEntity> getConfigList(List<Long> configIds);

    /**
     * 创建任务
     * @param entity
     * @return
     */
    VoiceUpgradeConfigEntity creat(VoiceUpgradeConfigEntity entity);

    /**
     * 分页列表
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageDTO<VoiceUpgradeConfigEntity> pageList(Integer pageNum, Integer pageSize);

    /**
     * 修改升级事务开关
     * @return
     */
    Boolean stopOrRecoverUpgrade(Long id);

    List<VoiceUpgradeConfigEntity> getConfigByIdListIgnoreTenantId(List<Long> configIdList);
}
