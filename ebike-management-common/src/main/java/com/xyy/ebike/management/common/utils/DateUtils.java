package com.xyy.ebike.management.common.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 日期工具类
 *
 * @author wxd
 * @date 2021-11-01 13:36
 */
public class DateUtils {

    /**
     * 将yyyyMMdd字符串日期转换成LocalDateTime格式的一天开始时间yyyyMMdd HH:MM:SS
     *
     * @param day
     * @return
     */
    public static LocalDateTime startOfDay(String day) {
        return LocalDate.parse(day, DateTimeFormatter.BASIC_ISO_DATE).atStartOfDay();
    }

    /**
     * 将yyyyMMdd字符串日期转换成LocalDateTime格式的一天开始时间yyyyMMdd HH:MM:SS
     *
     * @param day
     * @return
     */
    public static LocalDateTime endOfDay(String day) {
        LocalDateTime localDateTime = LocalDate.parse(day, DateTimeFormatter.BASIC_ISO_DATE).atStartOfDay();
        return localDateTime.with(LocalTime.MAX);
    }

    /**
     * 获取一小时间隔 当前时间为2021-02-15 11:43:00 得到时间范围为2021-02-15 11:00:00 - 2021-02-15 12:00:00
     *
     * @return
     */
    public static List<LocalDateTime> OneHourSplit() {
        LocalDateTime nowTime = LocalDateTime.now();
        LocalDateTime startTime = nowTime.toLocalDate().atTime(nowTime.getHour(), 0, 0);
        LocalDateTime endTime = null;
        if (nowTime.plusHours(1).getHour() == 0) {
            endTime = nowTime.toLocalDate().plusDays(1).atTime(0, 0, 0);
        } else {
            endTime = nowTime.toLocalDate().atTime(nowTime.plusHours(1).getHour(), 0, 0);
        }
        List<LocalDateTime> list = new ArrayList<>();
        list.add(startTime);
        list.add(endTime);
        return list;
    }

    public static String getNow() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return formatter.format(LocalDateTime.now());
    }

    public static String getNow(DateTimeFormatter formatter) {
        return formatter.format(LocalDateTime.now());
    }
}
