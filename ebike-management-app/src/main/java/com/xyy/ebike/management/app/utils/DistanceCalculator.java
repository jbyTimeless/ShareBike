package com.xyy.ebike.management.app.utils;

import com.xyy.ebike.management.api.dto.Location;

/**
 * 距离计算工具类，实现Haversine公式计算两点间距离
 */
public class DistanceCalculator {
    // 地球半径，单位：公里
    private static final double EARTH_RADIUS_KM = 6371.0;

    /**
     * 将角度转换为弧度
     */
    private static double toRadians(double degrees) {
        return degrees * Math.PI / 180.0;
    }

    /**
     * 使用Haversine公式计算两个经纬度点之间的距离（公里）
     * @param start 起点
     * @param end 终点
     * @return 两点之间的距离（公里）
     */
    public static double calculateDistance(Location start, Location end) {
        // 处理空值
        if (start == null || end == null) {
            return 0.0;
        }

        // 验证经纬度是否为空
        if (start.getLatitude() == null || start.getLongitude() == null ||
                end.getLatitude() == null || end.getLongitude() == null) {
            return 0.0;
        }

        // 转换为弧度
        double lat1 = toRadians(start.getLatitude());
        double lon1 = toRadians(start.getLongitude());
        double lat2 = toRadians(end.getLatitude());
        double lon2 = toRadians(end.getLongitude());

        // 计算经纬度差值
        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;

        // Haversine公式
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        // 计算距离（公里）
        return EARTH_RADIUS_KM * c;
    }
}
