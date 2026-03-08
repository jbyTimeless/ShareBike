package com.xyy.ebike.management.infrastructure.config;

import com.xyy.ebike.management.common.constant.Constants;
import org.redisson.Redisson;
import org.redisson.api.RBloomFilter;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @Author: miusen
 * @DateTime: 2021/11/25 16:30
 * @Description: TODO
 * <p>
 * Redis的三个框架：Jedis,Redisson,Lettuce
 * Redisson的宗旨是促进使用者对Redis的关注分离，从而让使用者能够将精力更集中地放在处理业务逻辑上
 */
@Configuration
public class RedissonConfig {

    @Value("${spring.redis.host}")
    private String host;
    @Value("${spring.redis.port}")
    private String port;
    @Value("${spring.redis.password}")
    private String password;

    private static RBloomFilter<String> locMapBloomFilter; // 经纬度   0
    private static RBloomFilter<String> addMapBloomFilter; // 中文地址  1

    public RBloomFilter<String> getLocMap() {
        return locMapBloomFilter;
    }

    public RBloomFilter<String> getAddMap() {
        return addMapBloomFilter;
    }

//    @Bean
    public RedissonClient getRedisson() {
        Config config = new Config();
        //单机模式  设置redis地址和密码
        String address = "redis://" + host + ":" + port;
        config.useSingleServer().
                setAddress(address).
                setPassword(password);
        RedissonClient redissonClient = Redisson.create(config);
        locMapBloomFilter = redissonClient.getBloomFilter(Constants.amap_location_pre);
        addMapBloomFilter = redissonClient.getBloomFilter(Constants.amap_address_remarks);
        //初始化布隆过滤器：预计元素为100000000L,误差率为3%
        locMapBloomFilter.tryInit(100000000L, 0.03);
        addMapBloomFilter.tryInit(100000000L, 0.03);
        return redissonClient;
    }


    // 布隆过滤器 https://www.cnblogs.com/ysocean/p/12594982.html
    // 布隆过滤器可以判断某个数据一定不存在，但是无法判断一定存在 :多个不同的数据通过hash函数算出来的结果是会有重复的，所以会存在某个位置是别的数据通过hash函数置为的1
    public Boolean isExist(Integer type, String key) {
        return type == 0 ? locMapBloomFilter.contains(key) : addMapBloomFilter.contains(key);
    }

    // 加入到Bloom filter
    public Boolean addIntoBloom(Integer type, String key) {
        return type == 0 ? locMapBloomFilter.add(key) : addMapBloomFilter.add(key);
    }


}
