package com.xyy.ebike.management.common.utils;

import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/23 4:55 下午
 */
public abstract class SleepUtils {

    public static void sleep(long timeout){
        if(timeout<=0){
            return;
        }
        try {
            TimeUnit.MILLISECONDS.sleep(timeout);
        } catch (InterruptedException e) {
            //ignore
        }
    }
}
