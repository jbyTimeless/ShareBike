package com.xyy.ebike.management.common.redis;

import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.data.redis.core.ZSetOperations;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;


/**
 * @Author guochaojun
 * @Description: redis操作接口
 * @Date 2021/9/26
 */
public interface RedisMapper {
    /**
     * 一般的set缓存操作
     *
     * @param key
     * @param value
     */
    void set(String key, Object value);

    /**
     * 一般的删除key操作
     *
     * @param key
     */
    void del(String key);

    /**
     * 一般的get缓存操作
     *
     * @param key
     * @return Object
     */
    <T> T get(String key);

    /**
     * 缓存的hash set操作
     *
     * @param key
     * @param hashKey
     * @param value
     */
    void hset(String key, String hashKey, Object value);

    /**
     * 缓存的hash get操作
     *
     * @param key
     * @param hashKey
     * @return T
     */
    <T> T hget(String key, String hashKey);

    /**
     * 缓存的hash mget操作
     *
     * @param key
     * @param hashKeys
     * @return T
     */
    List<Object> hmget(String key, List<String> hashKeys);

    /**
     * 缓存的hash scan操作
     *
     * @param key
     * @param options
     * @return T
     */
    <T> Cursor<T> hscan(String key, ScanOptions options);

    /**
     * 缓存的set scan操作
     *
     * @param key
     * @param options
     * @return T
     */
    <T> Cursor<T> sscan(String key, ScanOptions options);

    /**
     * 获得所有成员
     *
     * @param key
     * @return
     */
    Set members(String key);

    /**
     * 是否成员
     *
     * @param key
     * @param value
     * @return
     */
    boolean isMember(String key, Object value);

    /**
     * 缓存的set remove操作
     *
     * @param key
     * @param objects
     * @return T
     */
    long sremove(String key, Object... objects);

    /**
     * 缓存的setnx操作
     *
     * @param key
     * @param value
     * @return long
     */
    boolean setnx(String key,Object value);

    /**
     * 缓存的zset scan操作
     *
     * @param key
     * @param options
     * @return T
     */
    Cursor<ZSetOperations.TypedTuple<Object>> zscan(String key, ScanOptions options);

    /**
     * 缓存 的set add操作
     *
     * @param key
     * @return Long
     */
    Long sadd(String key, Object value);


    /**
     * 缓存有序集合zset add操作
     *
     * @param key
     * @param value
     * @param level
     * @return
     */
    void zsadd(String key, Object value, double level);

    /**
     * 缓存的zrange 操作
     *
     * @param key
     * @param start
     * @param stop
     * @return
     */
    Set<Object> zrange(String key, long start, long stop);

    /**
     * 缓存有序集合的移除操作
     *
     * @param key
     * @param start
     * @param stop
     */
    void zremoveRange(String key, long start, long stop);


    /**
     * 缓存有序集合的移除操作,通过score指定区间删除
     * @param key
     * @param start
     * @param stop
     */
    Long zremoveRangeByScore(String key, double start, double stop);

    /**
     * 缓存中获取有序队列信息数
     *
     * @param key
     * @return
     */
    Long zcard(String key);

    /**
     * 添加日志信息到list队列
     *
     * @param key
     * @param json
     */
    void lladd(String key, Object json);

    /**
     * 缓存删除子key
     *
     * @param key1
     * @param key2
     */
    long hdel(String key1, Object... key2);

    /**
     * 缓存获取整个hashMap
     *
     * @param key
     * @return
     */
    Map<String, Object> hgetall(String key);

    /**
     * hash增长值
     *
     * @param key
     * @param hashKey
     * @param value
     * @return
     */
    long hincrBy(String key, String hashKey, long value);


    /**
     * 存map
     *
     * @param key
     * @param map
     */
    void putAll(String key, Map<String, ?> map);


    /**
     * 删除队列的值
     *
     * @param key
     * @param count
     * @param value
     * @return
     */
    long lrem(String key, long count, Object value);


    /**
     * 获取队列的数据
     *
     * @param sourceKey
     * @param destinationKey
     * @return Object
     */
    Object rpoplpush(String sourceKey, String destinationKey);


    /**
     * 获取队列的数据(阻塞模式)
     *
     * @param sourceKey
     * @param destinationKey
     * @param time
     * @param unit
     * @return
     */
    Object brpoplpush(String sourceKey, String destinationKey, long time, TimeUnit unit);

    /**
     * 缓存带有效时间
     * @param key
     * @param value
     * @param timeout
     * @param timeUnit
     */
    void set(String key, String value, long timeout, TimeUnit timeUnit);

    /**
     * 从左边入队列
     * @param key
     * @param value
     */
    void lpush(String key, Object value);

    /**
     * 从右边阻塞出队列
     * @param key
     * @param timeout
     */
    Object brpop(String key, Duration timeout);

    /**
     * hset的pipe line操作，key集合和map的集合按顺序一一对应
     * @param keyList key的集合
     * @param listMap map的集合
     */
    void hsetPipeLined(List<String> keyList, List<Map<String, Object>> listMap);
}
