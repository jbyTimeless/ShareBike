package com.xyy.ebike.management.common.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.support.geo.Feature;
import com.alibaba.fastjson.support.geo.Geometry;
import com.xyy.common.constant.MsgCodeEnum;
import com.xyy.exception.BizException;
import org.geotools.geojson.geom.GeometryJSON;
import org.geotools.referencing.GeodeticCalculator;
import org.geotools.referencing.crs.DefaultGeographicCRS;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.operation.distance.DistanceOp;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class GeoUtils {

    private final static GeometryFactory geometryFactory = new GeometryFactory();

    /**
     * create a Polygon  创建一个多边形 [[0,0], [0,1]]
     *
     * @param pointStr [[0,0], [0,1]]
     * @return Polygon
     */
    public static Polygon createPolygon(String pointStr) {
        JSONArray obj = JSONObject.parseArray(pointStr);
        List<JSONArray> arr = JSONObject.toJavaObject(obj, List.class);
        List<Coordinate> coords = arr.stream().map(
                item -> {
                    JSONArray point = item;
                    return new Coordinate(point.getDouble(0), point.getDouble(1));
                }
        ).collect(Collectors.toList());
        // 首尾相接
        coords.add(coords.size(), coords.get(0));
        Polygon polygon = geometryFactory.createPolygon(coords.toArray(new Coordinate[coords.size()]));
        return polygon;
    }

    /**
     * create a point
     *
     * @return Point
     */
    public static Point createPoint(double lon, double lat) {
        Coordinate coord = new Coordinate(lon, lat);
        Point point = geometryFactory.createPoint(coord);
        return point;
    }

    /**
     * create a Circle  创建一个圆，圆心(x,y) 半径RADIUS 精度count
     *
     * @param x
     * @param y
     * @param radius
     * @param count
     * @return Polygon
     */
    public static Polygon createCircle(double x, double y, double radius, int count) {
        Point point = createPoint(x, y);
        Polygon polygon = (Polygon) point.buffer(radius * 180 / Math.PI / 6371000, count);
        return polygon;
    }

    public static Boolean intersect(String pointStr, Location location, Double radius, Integer count) {
        Polygon polygon = createPolygon(pointStr);
        Polygon circle = createCircle(location.getLng(), location.getLat(), radius * 180 / Math.PI / 6371000, count);
        Boolean intersection = circle.intersects(polygon);
//        circle.intersection(polygon).getArea();
        return intersection;
    }

    public static Boolean isPointInPolygon(Location location, String polygonJson) {
        Boolean result = false;
        Polygon polygon = createPolygon(polygonJson);
        Coordinate coordinate = new Coordinate(location.getLng(), location.getLat());
        Point point = geometryFactory.createPoint(coordinate);
        result = polygon.contains(point);
        return result;
    }

    public static Double pointToPolygonDistance(String pointJson, String polygonJson) {
        GeometryJSON jsonUtil = new GeometryJSON();
        try {
            Point point = jsonUtil.readPoint(pointJson);
//            Polygon polygon = jsonUtil.readPolygon(polygonJson);
            Polygon polygon = createPolygon(polygonJson);
            DistanceOp distanceOp = new DistanceOp(point, polygon);
            Coordinate[] coordinates = distanceOp.nearestPoints();
            if (coordinates.length < 2) {
                throw new BizException(MsgCodeEnum.EXCEPTION);
            }
            return pointToPointDistance(coordinates[0].getX(), coordinates[0].getY(), coordinates[1].getX(), coordinates[1].getY());
        } catch (IOException e) {
            e.printStackTrace();
            throw new BizException(MsgCodeEnum.EXCEPTION);
        }
    }


    public static Double pointToPointDistance(Double strLng, Double strLat, Double endLng, Double endLat) {
        // 84坐标系构造GeodeticCalculator DefaultGeographicCRS.WGS84
        GeodeticCalculator geodeticCalculator = new GeodeticCalculator();
        // 起点经纬度
        geodeticCalculator.setStartingGeographicPoint(strLng, strLat);
        // 末点经纬度
        geodeticCalculator.setDestinationGeographicPoint(endLng, endLat);
        // 计算距离，单位：米
        Double distance = geodeticCalculator.getOrthodromicDistance();
        return distance;
    }

    public static void featureToGeometry(String featureJson) {
        Geometry geometry = JSON.parseObject(featureJson, Geometry.class);
        Feature feature = new Feature();
        feature.setGeometry(geometry);
        System.out.println("--------------------------------");
        System.out.println(JSON.toJSONString(feature.getGeometry()));
    }

}
