package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.dto.DictDataCmd;
import com.xyy.ebike.management.api.clientobject.DictDataCO;
import com.xyy.ebike.management.api.query.DictDataListQuery;
import com.xyy.ebike.management.api.query.DictDataPageQuery;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 字典数据表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-26
 */
public interface DictDataService {

    /**
     * 创建字典数据
     * @param dictDataCmd
     * @return
     */
    Integer create(DictDataCmd dictDataCmd);

    /**
     * 更新字典数据
     * @param dictDataCmd
     * @return
     */
    Integer update(DictDataCmd dictDataCmd);

    /**
     * 删除字典数据
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 分页获取字典数据
     * @param dictDataPageQuery
     * @return
     */
    PageDTO<DictDataCO> getPageList(DictDataPageQuery dictDataPageQuery);

    /**
     * 获取字典数据列表
     * @param type
     * @return
     */
    List<DictDataCO> getListByType(String type);

    /**
     * 根据字典类型数组获取map
     * @param query
     * @return
     */
    Map<String, List<DictDataCO>> getMapByTypes(DictDataListQuery query);

}
