package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.clientobject.BusAppConfigCo;
import com.xyy.ebike.management.api.dto.BusAppConfigCmd;

/**
 * @author wxd
 * @date 2021-11-22 10:42
 */
public interface BusAppConfigService {
    Boolean addOrUpdate(BusAppConfigCmd cmd);

    Boolean update(BusAppConfigCmd cmd);

    BusAppConfigCo get(BusAppConfigCmd cmd);
}
