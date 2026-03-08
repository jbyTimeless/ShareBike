package com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.google.impl;

import com.alibaba.fastjson.JSONObject;
import com.xyy.ebike.management.common.constant.Constants;
import com.xyy.ebike.management.domain.entity.GoogleMapEntity;
import com.xyy.ebike.management.infrastructure.config.RedisOperate;
import com.xyy.ebike.management.infrastructure.gatewayimpl.rpc.map.google.GoogleMapStrategy;
import com.xyy.profile.annotation.JProfiler;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName GoogleMapStrategyImpl.java
 * @Description
 * @createTime 2021年12月30日 11:25:00
 */
@Service
@Slf4j
public class GoogleMapStrategyImpl implements GoogleMapStrategy {

    @Value("${third-server.gmap.key}")
    private String gkey;
    @Value("${third-server.gmap.geocodeUrl}")
    private String geocodeUrl;
    @Value("${third-server.gmap.regeocodeUrl}")
    private String regeocodeUrl;
    @Value("${third-server.gmap.language}")
    private String language;
    @Resource
    private RedisOperate redisInstance;
    @Resource
    private RestTemplate restTemplate;

//    @PostConstruct
//    public void init() {
//        log.info("---------------proxy---------------");
//            SimpleClientHttpRequestFactory simpleClientHttpRequestFactory = new SimpleClientHttpRequestFactory();
//            Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", 7890));//配置代理服务器
//            simpleClientHttpRequestFactory.setProxy(proxy);
//            restTemplate = new RestTemplate(simpleClientHttpRequestFactory);
//    }

    @JProfiler
    @Override
    public GoogleMapEntity getAddressByLocation(GoogleMapEntity entity) {
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyMMdd"));
        log.info("getAddress...google.param:[longitude,dimension]:[{},{}]", entity.getLongitude(), entity.getDimension());
        GoogleMapEntity gmap = null;
        String address = "";
        String longitude = keep6Bit(entity.getLongitude());
        String dimension = keep6Bit(entity.getDimension());
        address = redisInstance.get(Constants.amap_location_pre + longitude + "_" + dimension);//ampa116.481488_29.990464
        log.info("getAddress...cache.address:{}", address);
        if (StringUtils.isBlank(address)) {
            StringBuilder sb = new StringBuilder(regeocodeUrl);
            sb.append("?key=" + gkey).append("&latlng=" + dimension + "," + longitude).append("&language=" + language).append("&location_type=ROOFTOP|RANGE_INTERPOLATED|GEOMETRIC_CENTER");
            System.out.println(sb.toString());

            JSONObject ret = restTemplate.getForObject(sb.toString(), JSONObject.class);
            log.info("getAddress...google.query.ret:{}", ret);
            if (ret != null && !CollectionUtils.isEmpty(ret.getJSONArray("results"))) {
                JSONObject item = ret.getJSONArray("results").getJSONObject(0);
                if (item != null && !StringUtils.isEmpty(item.getString("formatted_address"))) {
                    address = item.getString("formatted_address");
                    gmap = JSONObject.parseObject(item.toJSONString(), GoogleMapEntity.class);
                    gmap.setFormattedAddress(address);
                    gmap.setLongitude(longitude);
                    gmap.setDimension(dimension);
                    gmap.setRemarks("ReverseGeocoding");   // ReverseGeocoding
                    int aviTime = (int) (Math.random() * 7 * 24 * 3600) + 180 * 24 * 3600;
                    redisInstance.set(Constants.amap_location_pre + longitude + "_" + dimension, address, aviTime, TimeUnit.SECONDS);// 180.00d~186.99天失效，时间不堆积
                    log.info("getAddress...google.++1.{}:{}", Constants.amap_location_count + date, redisInstance.incr(Constants.amap_location_count + date));
                    log.info("getAddress...google.gmap:{}", gmap);
                }
            }
        }
        if (null == gmap) {
            log.info("getAddress...cache.gmap1:{}", gmap);

            if (null != address && address.length() > 0) {
                gmap = new GoogleMapEntity(longitude, dimension, address);
                log.info("getAddress...cache.++1.{}:{};;{}:{}", Constants.amap_location_count + date, redisInstance.incr(Constants.amap_location_count + date)
                        , Constants.amap_location_cache + date, redisInstance.incr(Constants.amap_location_cache + date));
                log.info("getAddress...cache.gmap:{}", gmap);
            }
        }
        return gmap != null ? gmap : new GoogleMapEntity();
    }

    @JProfiler
    @Override
    public GoogleMapEntity getLocationByAddress(GoogleMapEntity entity) {
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyMMdd"));
        String addURL = entity.getFormattedAddress().replace(" ", "%20").replace("+", "%2B");
        log.info("getLocation...query param:{},address:{},addURL:{}", entity, entity.getFormattedAddress(), addURL);
        GoogleMapEntity result = null;
        String newAddress = "";
        try {
            newAddress = redisInstance.get(Constants.amap_address_pre + addURL);
            if (StringUtils.isBlank(newAddress)) {
                StringBuilder sb = new StringBuilder(geocodeUrl);
                sb.append("?key=" + gkey).append("&address=" + addURL).append("&language=" + language);
                JSONObject ret = restTemplate.getForObject(sb.toString(), JSONObject.class);
                log.info("getLocation...google.ret:{}", ret);
                if (ret != null && !CollectionUtils.isEmpty(ret.getJSONArray("results"))) {
                    JSONObject item = ret.getJSONArray("results").getJSONObject(0);
                    result = JSONObject.parseObject(item.toJSONString(), GoogleMapEntity.class);
                    JSONObject location = Optional.ofNullable(item).map(o -> o.getJSONObject("geometry")).map(b -> b.getJSONObject("location")).orElse(null);
                    if (null != location) {
                        newAddress = item.getString("formatted_address").replace(" ", "%20").replace("+", "%2B");
                        String lon = location.getString("lng");
                        String dim = location.getString("lat");
                        result.setRemarks("geocoding");
                        int aviTime = (int) (Math.random() * 7 * 24 * 3600) + 180 * 24 * 3600;
                        redisInstance.set(Constants.amap_address_pre + addURL, lon + "_" + dim, aviTime, TimeUnit.SECONDS);// 180.00d~186.99天失效，时间不堆积
                        redisInstance.set(Constants.amap_address_pre + newAddress, lon + "_" + dim, aviTime, TimeUnit.SECONDS);// 180.00d~186.99天失效，时间不堆积
                        log.info("getAddressByLocation...google.result:{}", result);
                        log.info("getAddressByLocation...google++1.{}:{}", Constants.amap_address_count + date, redisInstance.incr(Constants.amap_address_count + date));
                    }
                }
            }
            if (null == result) {

                if (null != newAddress && newAddress.length() > 0) {
                    result = new GoogleMapEntity(newAddress.split("_")[0], newAddress.split("_")[1], entity.getFormattedAddress());// addMap北京市朝阳区阜通东大街|6号:116.481488_29.990464
                    log.info("getLocationByAddress...从redis查询数据.result:{}", result);
                    log.info("getAddressByLocation...cache++1.{}:{};;{}:{}", Constants.amap_address_count + date, redisInstance.incr(Constants.amap_address_count + date)
                            , Constants.amap_address_cache + date, redisInstance.incr(Constants.amap_address_cache + date));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result != null ? result : new GoogleMapEntity();
    }

    // 精度：保留6位小数
    private String keep6Bit(String str) {
        if (!str.contains(".")) {
            return str;
        }
        str = str.split("\\.")[0] + "." + (str.split("\\.")[1] + "000000").substring(0, 6);
        return str;
    }
}
