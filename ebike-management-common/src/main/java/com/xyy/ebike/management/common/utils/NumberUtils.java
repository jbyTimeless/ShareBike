package com.xyy.ebike.management.common.utils;

import org.apache.commons.lang3.StringUtils;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/10/17 21:51
 */
public class NumberUtils {


    public static Integer parseInt(String str,Integer defaultValue){
        if(StringUtils.isEmpty(str)){
            return defaultValue;
        }
        try {
            return Integer.parseInt(str);
        }catch (Exception e){
            return defaultValue;
        }
    }
}
