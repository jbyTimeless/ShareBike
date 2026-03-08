package com.xyy.ebike.management.common.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

/**
 * @Description fastjson 工具
 * @Author HU WEI
 * Date 2021/9/23 5:27 下午
 */
public abstract class JsonUtils {

    public static <T> T fromJson(String jsonString, Class<T> clazz) {
        if(StringUtils.isBlank(jsonString) || clazz==null){
            return null;
        }
        return JSON.parseObject(jsonString, clazz);
    }

    public static <T> T fromJson(String jsonString, TypeReference<T> typeReference) {
        if(StringUtils.isBlank(jsonString) || typeReference==null){
            return null;
        }
        return JSON.parseObject(jsonString, typeReference);
    }

    public static <T> List<T> fromJsonArray(String jsonArray, Class<T> clazz) {
        if(StringUtils.isBlank(jsonArray) || clazz==null){
            return null;
        }
        return JSON.parseArray(jsonArray, clazz);
    }

    public static String toJson(Object object) {
        return toJsonWithDateFormat(object, "yyyy-MM-dd HH:mm:ss");
    }

    public static String toJsonWithDateFormat(Object object,String pattern) {
        if(object==null){
            return null;
        }
        return JSON.toJSONStringWithDateFormat(object, pattern);
    }
}
