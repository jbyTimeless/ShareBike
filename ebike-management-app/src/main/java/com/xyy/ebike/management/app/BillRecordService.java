package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.api.clientobject.BillRecordCo;
import com.xyy.ebike.management.api.dto.BillRecordAddCmd;
import com.xyy.ebike.management.api.dto.BillRecordCmd;

/**
 * 下载任务
 *
 * @author wxd
 * @date 2021-11-01 19:42
 */
public interface BillRecordService {
    /**
     * 下载任务列表
     *
     * @param pageQuery 分页条件
     * @return 结果
     */
    PageDTO<BillRecordCo> list(PageQuery pageQuery);

    BillRecordCo getById(BillRecordCmd cmd);

    BillRecordCo addAndUpdate(BillRecordAddCmd cmd);
}
