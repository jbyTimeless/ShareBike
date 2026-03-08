package com.xyy.ebike.management.controller;

import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.PartApi;
import com.xyy.ebike.management.api.dto.PartCmd;
import com.xyy.ebike.management.app.PartService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description
 * @Date 2021/12/21
 * @Created HTZ
 */
@RestController
public class PartController implements PartApi {

    @Autowired
    private PartService partService;

    /**
     * 配件入库
     *
     * @param cmd
     * @return
     */
    @JProfiler
    @Override
    public Result<Boolean> insert(PartCmd cmd) {
        return ResultHelper.success(partService.insert(cmd));
    }

    /**
     * 配件批量入库
     *
     * @param cmd
     * @return
     */
    @JProfiler
    @Override
    public Result<Boolean> batchInsert(List<PartCmd> cmd) {
        partService.batch(cmd);
        return ResultHelper.success();
    }

    /**
     * 删除配件
     *
     * @param cmd
     */
    @JProfiler
    @Override
    public Result<Boolean> delete(PartCmd cmd) {
        return ResultHelper.success(partService.delete(cmd));
    }
}
