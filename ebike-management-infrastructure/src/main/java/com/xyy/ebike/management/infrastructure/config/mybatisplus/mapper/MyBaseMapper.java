package com.xyy.ebike.management.infrastructure.config.mybatisplus.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;


/**
 * 自定义BaseMapper
 *
 * @author wxd
 * @2021年11月11日20:20:10
 */
public interface MyBaseMapper<T> extends BaseMapper<T> {

    /**
     * 逻辑删除
     *
     * @param entity  删除实体new T(),传入null会导致自动填@充失效
     * @param wrapper 条件
     * @return 操作条数
     */
    int logicDeleteByWrapper(@Param(Constants.ENTITY) T entity, @Param(Constants.WRAPPER) Wrapper<T> wrapper);

    /**
     * 批量插入 仅适用于mysql
     *
     * @param entityList 实体列表
     * @return 影响行数
     */
    Integer insertBatchSomeColumn(Collection<T> entityList);

    /**
     * 批量更新
     * @param list
     * @return
     */
    Integer updateBatch(@Param("list") List<T> list);
}
