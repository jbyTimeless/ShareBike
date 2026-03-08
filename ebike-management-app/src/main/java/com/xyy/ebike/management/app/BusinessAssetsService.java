package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.BusinessAssetsCO;
import com.xyy.ebike.management.api.dto.BaseCmd;

/**
 * @author wxd
 * @date 2022-07-22 16:32
 */
public interface BusinessAssetsService {
    BusinessAssetsCO info(BaseCmd cmd);
}
