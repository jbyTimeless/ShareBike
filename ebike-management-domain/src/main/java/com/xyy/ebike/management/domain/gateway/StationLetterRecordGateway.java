package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.StationLetterEntity;

/**
 * <p>
 * 站内信模板表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-21
 */
public interface StationLetterRecordGateway {

    /**
     * 新建
     * @param entity
     * @return
     */
    Long create(StationLetterEntity entity);

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @param entity
     * @return
     */
    PageDTO<StationLetterEntity> pageList(Integer pageNum,Integer pageSize,StationLetterEntity entity);

    /**
     * 根据id获取详情
     * @param id
     * @return
     */
    StationLetterEntity getById(Long id);
}
