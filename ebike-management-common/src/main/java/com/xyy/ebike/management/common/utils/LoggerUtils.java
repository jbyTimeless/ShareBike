package com.xyy.ebike.management.common.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/9/24 3:07 下午
 */
public abstract class LoggerUtils {

    public static Logger OPERATION = LoggerFactory.getLogger("operation");

    public static void operationLog(Object data){
        if(data==null){
            return;
        }
        OPERATION.info(JsonUtils.toJson(data));
    }
}
