package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.factory;

import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.ali.strategy.AliSmsRpcStrategy;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.cl.strategy.ClSmsRpcStrategy;

import java.util.Iterator;
import java.util.ServiceLoader;

/**
 * 短信服务实现工厂
 *
 * @author wxd
 * @date 2021-12-29 14:12
 */
public class SmsRpcImplFactory {

    public static AliSmsRpcStrategy aliSms() {
        AliSmsRpcStrategy ali = null;
        ServiceLoader<AliSmsRpcStrategy> serviceLoader = ServiceLoader.load(AliSmsRpcStrategy.class);
        Iterator<AliSmsRpcStrategy> services = serviceLoader.iterator();
        if (services.hasNext()) {
            ali = services.next();
        }
        return ali;
    }

    public static ClSmsRpcStrategy cl() {
        ClSmsRpcStrategy cl = null;
        ServiceLoader<ClSmsRpcStrategy> serviceLoader = ServiceLoader.load(ClSmsRpcStrategy.class);
        Iterator<ClSmsRpcStrategy> services = serviceLoader.iterator();
        if (services.hasNext()) {
            cl = services.next();
        }
        return cl;
    }
}
