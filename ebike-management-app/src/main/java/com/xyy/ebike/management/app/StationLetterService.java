package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.ebike.management.api.clientobject.StationLetterCo;
import com.xyy.ebike.management.api.dto.StationLetterCmd;
import com.xyy.ebike.management.api.query.StationLetterQuery;

/**
 * <p
 * 站内信模板表 服务类
 * </p
 *
 * @author liu'li'yi
 * @since 2022-02-18
 */
public interface StationLetterService {

    /**
     * 新增
     *
     * @param cmd
     * @return
     */
    Long create(StationLetterCmd cmd);

    /**
     * 删除
     *
     * @param id
     */
    void delete(Long id);

    /**
     * 修改
     *
     * @param cmd
     */
    void update(StationLetterCmd cmd);

    /**
     * 根据id获取
     *
     * @param id
     * @return
     */
    StationLetterCo selectById(Long id);

    /**
     * 分页列表
     *
     * @param query
     * @return
     */
    PageDTO<StationLetterCo> pageList(StationLetterQuery query);

    /**
     * 发送站内信
     *
     * @param cmd
     */
    void sendStationLetter(StationLetterCmd cmd);
}
