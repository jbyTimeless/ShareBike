package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.domain.entity.DictTypeEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/5 17:18
 */
public interface DictTypeGateway {
    /**
     * 新增字典类型
     * @param entity
     * @return
     */
    Integer create(DictTypeEntity entity);

    /**
     * 更新字典类型
     * @param entity
     * @return
     */
    Integer update(DictTypeEntity entity);

    /**
     * 删除字典类型
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 分页查询字典类型
     * @param
     * @return
     */
    PageDTO<DictTypeEntity> getPageList(PageQuery pageQuery);

    /**
     * 获取字典类型列表
     * @return
     */
    List<DictTypeEntity> getList();
}
