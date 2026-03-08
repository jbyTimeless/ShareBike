package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.clientobject.CarPackageCo;
import com.xyy.ebike.management.api.dto.CarPackageCmd;
import com.xyy.ebike.management.api.query.CarPackagePageQuery;
import com.xyy.ebike.management.api.validation.CreateGroup;
import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/1/4 15:22
 */
@FeignClient(name = "ebike-management", contextId = "carPackage")
public interface CarPackageApi {

    /**
     * 新增车辆套餐
     * @param cmd
     * @return
     */
    @PostMapping("carPackage/add")
    Result<Boolean> add(@RequestBody @Validated(CreateGroup.class) CarPackageCmd cmd);

    /**
     * 新增车辆套餐
     * @param cmd
     * @return
     */
    @PostMapping("carPackage/update")
    Result<Boolean> update(@RequestBody @Validated(UpdateGroup.class)CarPackageCmd cmd);

    /**
     * 新增车辆套餐
     * @param cmd
     * @return
     */
    @PostMapping("carPackage/delete")
    Result<Boolean> delete(@RequestBody @Validated(DeleteGroup.class)CarPackageCmd cmd);

    /**
     * 新增车辆套餐
     * @param cmd
     * @return
     */
    @PostMapping("carPackage/getById")
    Result<CarPackageCo> getById(@RequestBody @Validated(QueryGroup.class)CarPackageCmd cmd);


    /**
     * 新增车辆套餐
     * @param pageQuery
     * @return
     */
    @PostMapping("carPackage/page")
    Result<PageDTO<CarPackageCo>> getPageList(@RequestBody @Validated CarPackagePageQuery pageQuery);

}
