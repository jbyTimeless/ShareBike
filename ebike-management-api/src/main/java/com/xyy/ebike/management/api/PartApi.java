package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.PartCmd;
import com.xyy.ebike.management.api.validation.CreateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @Description
 * @Date 2021/12/21
 * @Created HTZ
 */
@FeignClient(name = "ebike-management", contextId = "part")
public interface PartApi {

    /**
     * 配件入库
     *
     * @param cmd
     * @return
     */
    @PostMapping("part/insert")
    Result<Boolean> insert(@RequestBody @Validated(CreateGroup.class) PartCmd cmd);

    /**
     * 配件批量入库
     *
     * @param cmd
     * @return
     */
    @PostMapping("part/batchInsert")
    Result<Boolean> batchInsert(@RequestBody @Validated(CreateGroup.class) List<PartCmd> cmd);

    /**
     * 删除配件
     */
    @PostMapping("part/delete")
    Result<Boolean> delete(@RequestBody @Validated PartCmd cmd);
}
