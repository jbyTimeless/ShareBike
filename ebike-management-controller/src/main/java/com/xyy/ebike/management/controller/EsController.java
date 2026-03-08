package com.xyy.ebike.management.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.xyy.common.utils.ResultHelper;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.EsApi;
import com.xyy.ebike.management.api.co.EsPageResult;
import com.xyy.ebike.management.api.co.EsSAPageResult;
import com.xyy.ebike.management.api.query.EsPageQuery;
import com.xyy.ebike.management.app.es.service.EsQueryService;
import org.dromara.easyes.core.biz.EsPageInfo;
import org.dromara.easyes.core.biz.SAPageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EsController implements EsApi {

    @Autowired
    private EsQueryService queryService;

    @Override
    public Result<EsPageResult<Object>> pageQuery(EsPageQuery esPageQuery) {
        EsPageInfo<Object> objectEsPageInfo = queryService.pageQuery(esPageQuery);
        if (objectEsPageInfo != null && CollectionUtil.isNotEmpty(objectEsPageInfo.getList())) {
            EsPageResult<Object> esPageResult = new EsPageResult<>();
            BeanUtils.copyProperties(objectEsPageInfo, esPageResult);
            return ResultHelper.success(esPageResult);
        }
        return ResultHelper.success(new EsPageResult<>());
    }

    @Override
    public Result<EsSAPageResult<Object>> searchAfterPage(EsPageQuery esPageQuery) {
        SAPageInfo<Object> objectEsPageInfo = queryService.searchAfterPage(esPageQuery);
        if (objectEsPageInfo != null && CollectionUtil.isNotEmpty(objectEsPageInfo.getList())) {
            EsSAPageResult<Object> esSAPageResult = new EsSAPageResult<>();
            BeanUtils.copyProperties(objectEsPageInfo, esSAPageResult);
            return ResultHelper.success(esSAPageResult);
        }
        return ResultHelper.success(new EsSAPageResult<>());
    }
}
