package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.StationLetterCo;
import com.xyy.ebike.management.api.clientobject.StationLetterDetailCo;
import com.xyy.ebike.management.api.query.StationLetterQuery;

/**
 * <p>
 * 站内信模板表 服务类
 * </p>
 *
 * @author liu'li'yi
 * @since 2022-02-21
 */
public interface StationLetterRecordService {

    /**
     * 分页列表
     * @param query
     * @return
     */
    PageDTO<StationLetterCo> pageList(StationLetterQuery query);

    /**
     * 根据id获取详情
     * @param id
     * @return
     */
    StationLetterDetailCo getById(Long id);
}
