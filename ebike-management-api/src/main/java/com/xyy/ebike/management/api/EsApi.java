package com.xyy.ebike.management.api;

import com.xyy.dto.Result;
import com.xyy.ebike.management.api.co.EsPageResult;
import com.xyy.ebike.management.api.co.EsSAPageResult;
import com.xyy.ebike.management.api.query.EsPageQuery;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ebike-management", contextId = "es")
public interface EsApi {


    @PostMapping("/mgt/es/pageQuery")
    Result<EsPageResult<Object>> pageQuery(@RequestBody EsPageQuery esPageQuery);

    @PostMapping("/mgt/es/searchAfterPage")
    Result<EsSAPageResult<Object>> searchAfterPage(@RequestBody EsPageQuery esPageQuery);
}
