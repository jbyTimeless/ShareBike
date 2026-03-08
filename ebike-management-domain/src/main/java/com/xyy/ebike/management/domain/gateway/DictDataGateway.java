package com.xyy.ebike.management.domain.gateway;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.domain.entity.DictDataEntity;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/8 11:50
 */
public interface DictDataGateway {

    /**
     * 创建字典数据
     * @param entity
     * @return
     */
    Integer create(DictDataEntity entity);

    /**
     * 编辑字典数据
     * @param entity
     * @return
     */
    Integer update(DictDataEntity entity);

    /**
     * 删除字典数据
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 分页查询字典数据
     * @param pageQuery
     * @return
     */
    PageDTO<DictDataEntity> getPageList(PageQuery pageQuery);

    /**
     * 字典数据列表
     * @param types
     * @return
     */
    List<DictDataEntity> getListByType(List<String> types);
}
