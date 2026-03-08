package com.xyy.ebike.management.common.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.core.*;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.TimeUnit;


/**
 * @Author guochaojun
 * @Description: redis操作实现
 * @Date 2021/9/26
 */
@Service
public class RedisMapperImpl implements RedisMapper {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Resource(name = "redisTemplate")
    private HashOperations<String, String, Object> opsForHash;

    @Resource(name = "redisTemplate")
    private SetOperations<String, Object> opsForSet;

    @Resource(name = "redisTemplate")
    private ValueOperations<String, Object> opsForValue;

    @Resource(name = "redisTemplate")
    private ZSetOperations<String, Object> opsForZSet;

    @Resource(name = "redisTemplate")
    private ListOperations<String, Object> opsForList;

    @Override
    public void set(String key, Object value) {
        opsForValue.set(key, value);
    }

    @Override
    public void del(String key) {
        redisTemplate.delete(key);
    }

    @Override
    public <T> T get(String key) {
        return (T) opsForValue.get(key);
    }

    @Override
    public void hset(String key, String propName, Object value) {
        opsForHash.put(key, propName, value);
    }

    @Override
    public <T> T hget(String key, String propName) {
        return (T) opsForHash.get(key, propName);
    }

    @Override
    public List<Object> hmget(String key, List<String> hashKeys) {
        return opsForHash.multiGet(key, hashKeys);
    }

    @Override
    public <T> Cursor<T> sscan(String key, ScanOptions options) {
        return (Cursor<T>) opsForSet.scan(key, options);
    }

    @Override
    public <T> Cursor<T> hscan(String key, ScanOptions options) {
        return (Cursor<T>) opsForHash.scan(key, options);
    }

    @Override
    public Set members(String key) {
        return opsForSet.members(key);
    }

    @Override
    public boolean isMember(String key, Object value) {
        return opsForSet.isMember(key, value);
    }

    @Override
    public long sremove(String key, Object... objects) {
        return opsForSet.remove(key, objects);
    }

    @Override
    public Long sadd(String key, Object value) {
        return opsForSet.add(key, value);
    }

    @Override
    public boolean setnx(String key, Object value) {
        return opsForValue.setIfAbsent(key, value);
    }

    @Override
    public void zsadd(String key, Object value, double level) {
        opsForZSet.add(key, value, level);
    }

    @Override
    public Set<Object> zrange(String key, long start, long stop) {
        return opsForZSet.range(key, start, stop);
    }

    @Override
    public void zremoveRange(String key, long start, long stop) {
        opsForZSet.removeRange(key, start, stop);
    }

    @Override
    public Long zremoveRangeByScore(String key, double start, double stop) {
        return opsForZSet.removeRangeByScore(key, start, stop);
    }

    @Override
    public Long zcard(String key) {
        return opsForZSet.zCard(key);
    }

    @Override
    public void lladd(String key, Object json) {
        opsForList.leftPush(key, json);
    }

    @Override
    public long hdel(String key1, Object... key2) {
        return opsForHash.delete(key1, key2);
    }

    @Override
    public Map<String, Object> hgetall(String key) {
        return redisTemplate.execute(new RedisCallback<Map<String, Object>>() {
            @Override
            public Map<String, Object> doInRedis(RedisConnection connection) throws DataAccessException {
                Map<byte[], byte[]> bytesMap = connection.hashCommands().hGetAll(key.getBytes());
                Map<String, Object> resultMap = new HashMap<>();
                for (Map.Entry<byte[],byte[]> entry : bytesMap.entrySet()) {
                    String itemKey = new String(entry.getKey());

                    Jackson2JsonRedisSerializer serializer = new Jackson2JsonRedisSerializer(Object.class);
                    Object itemValue = serializer.deserialize(entry.getValue());
                    resultMap.put(itemKey, itemValue);
                }
                return resultMap;
            }
        });
    }

    @Override
    public long hincrBy(String key, String hashKey, long value) {
        return opsForHash.increment(key, hashKey, value);
    }

    @Override
    public Cursor<ZSetOperations.TypedTuple<Object>> zscan(String key, ScanOptions options) {
        return opsForZSet.scan(key, options);
    }

    @Override
    public void putAll(String key, Map<String, ?> map) {
        opsForHash.putAll(key, map);
    }

    @Override
    public long lrem(String key, long count, Object value) {
        return opsForList.remove(key, count, value);
    }

    @Override
    public Object rpoplpush(String sourceKey, String destinationKey) {
        return opsForList.rightPopAndLeftPush(sourceKey, destinationKey);
    }

    @Override
    public Object brpoplpush(String sourceKey, String destinationKey, long time, TimeUnit unit) {
        return opsForList.rightPopAndLeftPush(sourceKey, destinationKey, time, unit);
    }

    @Override
    public void set(String key, String value, long timeout, TimeUnit timeUnit) {
        opsForValue.set(key, value, timeout, timeUnit);
    }

    @Override
    public void lpush(String key, Object value) {
        opsForList.leftPush(key, value);
    }

    @Override
    public Object brpop(String key, Duration timeout) {
        return opsForList.rightPop(key, timeout);
    }

    @Override
    public void hsetPipeLined(List<String> keyList, List<Map<String, Object>> listMap) {
        redisTemplate.executePipelined(new RedisCallback<Long>() {
            @Override
            public Long doInRedis(RedisConnection connection) throws DataAccessException {
                connection.openPipeline();
                for (int i = 0; i < keyList.size(); i++) {
                    String key = keyList.get(i);
                    Map<String, Object> value = listMap.get(i);
                    Map<byte[], byte[]> bytesMap = new HashMap<>(value.size());
                    for (Map.Entry<String,Object> entry : value.entrySet()) {
                        String itemKey = entry.getKey();
                        Object itemValue = entry.getValue();
                        if (Objects.isNull(itemValue)) {
                            continue;
                        }
                        Jackson2JsonRedisSerializer serializer = new Jackson2JsonRedisSerializer(Object.class);
                        byte[] bytesItemValue = serializer.serialize(itemValue);
                        bytesMap.put(itemKey.getBytes(), bytesItemValue);
                    }
                    if (!bytesMap.isEmpty()) {
                        connection.hMSet(key.getBytes(), bytesMap);
                    }
                }
                return null;
            }
        }, redisTemplate.getHashValueSerializer());
    }
}
