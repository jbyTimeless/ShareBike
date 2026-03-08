package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.DictTypeCO;
import com.xyy.ebike.management.api.dto.DictTypeCmd;
import com.xyy.ebike.management.api.query.DictTypePageQuery;
import com.xyy.ebike.management.api.query.DictTypeQuery;

import java.util.List;

/**
 * <p>
 * 字典类型表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-10-26
 */
public interface DictTypeService {

    /**
     * 新建字典类型
     * @param dictTypeCmd
     * @return
     */
    Integer create(DictTypeCmd dictTypeCmd);

    /**
     * 更新字典类型
     * @param dictTypeCmd
     * @return
     */
    Integer update(DictTypeCmd dictTypeCmd);

    /**
     * 删除字典类型
     * @param id
     * @return
     */
    Integer delete(Long id);

    /**
     * 分页查询字典类型
     * @param dictTypePageQuery
     * @return
     */
    PageDTO<DictTypeCO> getPageList(DictTypePageQuery dictTypePageQuery);

    /**
     * 获取字典类型列表
     * @return
     */
    List<DictTypeCO> getList(DictTypeQuery dictTypeQuery);
}
