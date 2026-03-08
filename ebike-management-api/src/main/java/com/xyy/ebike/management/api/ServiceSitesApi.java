package com.xyy.ebike.management.api;

import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dto.ServiceSitesCmd;
import com.xyy.ebike.management.api.dto.ServiceSitesPageQuery;
import com.xyy.ebike.management.api.vo.ServiceSitesVo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(name = "ebike-management", contextId = "serviceSites")
public interface ServiceSitesApi {


    @PostMapping("/sites/saveOrUpdate")
    Result<Void> saveOrUpdate(@RequestBody ServiceSitesCmd cmd);

    @PostMapping("/sites/del")
    Result<Void> delete(@RequestBody ServiceSitesCmd cmd);

    @PostMapping("/sites/page")
    Result<PageDTO<ServiceSitesVo>> page(@RequestBody ServiceSitesPageQuery pageQuery);

    @PostMapping("/sites/getById")
    Result<ServiceSitesVo> getById(@RequestBody ServiceSitesCmd cmd);

}
