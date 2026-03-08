package com.xyy.ebike.management;

import java.util.UUID;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/10/26 9:48 上午
 */
public class TestId {


    public static void main(String[] args) {
        for(int i=0;i<10;i++) {
            String uuid = UUID.randomUUID().toString();
            System.out.println(uuid);
        }
        long v1 = System.currentTimeMillis();
        for(int i=1;i<10;i++) {
            System.out.println(Long.toHexString(v1+1000*i));
        }

    }
}
