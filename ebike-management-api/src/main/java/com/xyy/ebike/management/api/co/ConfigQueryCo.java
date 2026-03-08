package com.xyy.ebike.management.api.co;

import lombok.Data;

import java.util.List;

/**
 * @Package com.xyy.ebattery.tcp.api.co
 * @Author AeroX
 * @Date 2025/6/17上午11:20
 */
@Data
public class ConfigQueryCo extends BaseCo {
    private List<result> resultList ;
    @Data
    public static class result{
        private String id;
        private String value;
    }

}
