package com.xyy.ebike.management.app;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyy.dto.PageDTO;
import com.xyy.dto.Result;
import com.xyy.ebike.management.api.dataobject.ServiceSitesDO;
import com.xyy.ebike.management.api.dto.ServiceSitesCmd;
import com.xyy.ebike.management.api.dto.ServiceSitesPageQuery;
import com.xyy.ebike.management.api.vo.ServiceSitesVo;

import java.util.List;

public interface IServiceSitesService extends IService<ServiceSitesDO> {
    PageDTO<ServiceSitesVo> getSitesPage(ServiceSitesPageQuery pageQuery);

    List<ServiceSitesVo> getChildren(Integer fatherId);

    Result<Void> delete(ServiceSitesCmd cmd);
}
