package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.domain.entity.StationLetterEntity;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/18 11:07
 */
public interface StationLetterGateway {

    /**
     * 新增
     *
     * @param entity
     * @return
     */
    Long create(StationLetterEntity entity);

    /**
     * 删除
     *
     * @param id
     */
    void delete(Long id);

    /**
     * 修改
     *
     * @param entity
     */
    void update(StationLetterEntity entity);

    /**
     * 根据id获取
     *
     * @param id
     * @return
     */
    StationLetterEntity selectById(Long id);

    /**
     * 分页列表
     *
     * @param entity
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageDTO<StationLetterEntity> pageList(StationLetterEntity entity, Integer pageNum, Integer pageSize);

}
