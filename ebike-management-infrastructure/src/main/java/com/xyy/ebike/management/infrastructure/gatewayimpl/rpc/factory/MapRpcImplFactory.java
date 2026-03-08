package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.factory;

import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.gaode.GaodeMapStrategy;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.google.GoogleMapStrategy;

import java.util.Iterator;
import java.util.ServiceLoader;

/**
 * 短信服务实现工厂
 *
 * @author wxd
 * @date 2021-12-29 14:12
 */
public class MapRpcImplFactory {

    public static GaodeMapStrategy gaodeMapStrategy() {
        GaodeMapStrategy gaode = null;
        ServiceLoader<GaodeMapStrategy> serviceLoader = ServiceLoader.load(GaodeMapStrategy.class);
        Iterator<GaodeMapStrategy> services = serviceLoader.iterator();
        if (services.hasNext()) {
            gaode = services.next();
        }
        return gaode;
    }

    public static GoogleMapStrategy googleMapStrategy() {
        GoogleMapStrategy google = null;
        ServiceLoader<GoogleMapStrategy> serviceLoader = ServiceLoader.load(GoogleMapStrategy.class);
        Iterator<GoogleMapStrategy> services = serviceLoader.iterator();
        if (services.hasNext()) {
            google = services.next();
        }
        return google;
    }
}
