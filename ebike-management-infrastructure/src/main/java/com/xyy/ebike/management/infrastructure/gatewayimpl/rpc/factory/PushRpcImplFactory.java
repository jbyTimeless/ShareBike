package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.factory;

import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.jpush.strategy.JpushRpcStrategy;

import java.util.Iterator;
import java.util.ServiceLoader;

/**
 * app推送服务工厂
 * @author liu'li'yi
 * @description
 * @date 2021/12/30 9:20
 */
public class PushRpcImplFactory {

    public static JpushRpcStrategy jgPush() {
        JpushRpcStrategy jpush = null;
        ServiceLoader<JpushRpcStrategy> serviceLoader = ServiceLoader.load(JpushRpcStrategy.class);
        Iterator<JpushRpcStrategy> services = serviceLoader.iterator();
        if (services.hasNext()) {
            jpush = services.next();
        }
        return jpush;
    }
}
