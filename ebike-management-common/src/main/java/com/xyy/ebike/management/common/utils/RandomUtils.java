package com.xyy.ebike.management.common.utils;

import java.util.Random;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/31 10:39 下午
 */
public abstract class RandomUtils {


    /**
     * 生成 length 位随机数字
     * @param length
     * @return
     */
    public static String randomNumbers(int length){
        if(length<1){
            return "";
        }
        StringBuilder randomNumbers = new StringBuilder();
        for (int i = 0; i < length; i++) {
            randomNumbers.append(new Random().nextInt(10));
        }
        return randomNumbers.toString();
    }
}
