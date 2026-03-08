package com.xyy.ebike.management.infrastructure.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.RedisStringCommands;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.types.Expiration;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.data.redis.support.atomic.RedisAtomicLong;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @author zms
 * @Time 2021/05/08 11:20
 */
@Component
public class RedisOperate {

    private Logger log=LoggerFactory.getLogger(this.getClass());

    private RedisTemplate<String,Object> redisTemplate;

    @Autowired(required = false)
    public void setRedisTemplate(RedisTemplate redisTemplate) {
        RedisSerializer stringSerializer = new StringRedisSerializer();
        redisTemplate.setKeySerializer(stringSerializer);
        redisTemplate.setValueSerializer(stringSerializer);
        redisTemplate.setHashKeySerializer(stringSerializer);
        redisTemplate.setHashValueSerializer(stringSerializer);
        this.redisTemplate = redisTemplate;
    }

    //外部也获取
    public RedisTemplate<String, Object> getRedisTemplate() {
        return redisTemplate;
    }
    /**
     * 设置键值
     * @param key
     * @param value
     */
    public boolean set(String key, String value) {
        try {
            redisTemplate.opsForValue().set(key,value);
            return true;
//            return redisTemplate.execute((RedisCallback<Boolean>) connection -> {
//                Boolean b=connection.set(key.getBytes(),value.getBytes());
//                return b;
//            });
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
            return false;
        }
    }


    public boolean set(String key, String value,int seconds) {
        try {
            redisTemplate.opsForValue().set(key,value,seconds);
            return true;
//            return redisTemplate.execute((RedisCallback<Boolean>) connection -> {
//                Boolean b=connection.set(key.getBytes(),value.getBytes(), Expiration.seconds(seconds), RedisStringCommands.SetOption.UPSERT);
//                return b;
//            });
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
            return false;
        }
    }

    /**
     * 写入缓存带有效期
     * @param key string key
     * @param value string value
     * @param expireTime Long 过期时间
     * @param timeUnit TimeUnit 时间格式
     * @author Mr.Zhang
     * @since 2020-04-13
     * @return bool
     */
    public boolean set(final String key, Object value, int expireTime, TimeUnit timeUnit) {
        boolean result = false;
        try {
            redisTemplate.opsForValue().set(key, value, expireTime, timeUnit);
            result = true;
        } catch (Exception e) {
            log.error("redis操作异常：{}",e);
            return false;
        }
        return result;
    }



    /**
     * 获取键值
     * @param key
     * @return
     */
    public String get(String key) {
        try {
//            byte[] result = redisTemplate.execute((RedisCallback<byte[]>) connection -> connection.get(key.getBytes()));
//            if (result==null || result.length<=0){
//                return "";
//            }
//            return new String(result);
            Object obj = redisTemplate.opsForValue().get(key);
            return obj == null?"":obj.toString();
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
            return "";
        }
    }

    public String getII(String key) {
        try {
            Object obj = redisTemplate.opsForValue().get(key);
            return obj == null?"":obj.toString();
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
            return "";
        }
    }


    /**
     * 清除key
     * @param key
     */
    public boolean del(String key) {
        return redisTemplate.delete(key);
    }

    /**
     * 往set集合中添加多个元素
     * @param key
     * @param value
     */
    public long sadd(String key, byte[]... value) {
        try {
            return redisTemplate.execute((RedisCallback<Long>) connection -> {
                return connection.sAdd(key.getBytes(),value);
            });
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
            return 0L;
        }
    }

    /**
     * 返回key的set集合元素总数
     * @param key
     */
    public Long scard(String key) {
        try {
            return redisTemplate.execute((RedisCallback<Long>) connection -> {
                return connection.sCard(key.getBytes());
            });
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
            return 0L;
        }
    }

    /**
     * 返回key的set集合是否存在某个成员元素
     * @param key
     */
    public Boolean sismember(String key,String member) {
        return redisTemplate.execute((RedisCallback<Boolean>) connection -> {
            return connection.sIsMember(key.getBytes(),member.getBytes());
        });
    }




    /**
     * 往map中添加多个元素
     * @param key
     * @param map
     */
    public void hmset(String key, Map<String,Object> map)   {
        Map<byte[],byte[]> nmap=new HashMap<>();
        for(Map.Entry<String, Object> entry : map.entrySet()){
            String mapKey = entry.getKey();
            Object mapValue = entry.getValue();
            if (mapValue==null){
                mapValue="";
            }
            nmap.put(mapKey.getBytes(),mapValue.toString().getBytes());
        }
        try {
            redisTemplate.execute((RedisCallback<Void>) connection -> {
                connection.hMSet(key.getBytes(),nmap);
                return null;
            });
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
    }

    public void hmset(String key, Map<String,Object> map,int seconds)   {
        Map<byte[],byte[]> nmap=new HashMap<>();
        for(Map.Entry<String, Object> entry : map.entrySet()){
            String mapKey = entry.getKey();
            Object mapValue = entry.getValue();
            if (mapValue==null){
                mapValue="";
            }
            nmap.put(mapKey.getBytes(),mapValue.toString().getBytes());
        }
        try {
            redisTemplate.execute((RedisCallback<Void>) connection -> {
                connection.hMSet(key.getBytes(),nmap);
                return null;
            });
            redisTemplate.expire(key,seconds,TimeUnit.SECONDS);
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
    }



    /**
     * 从map获取值多个元素
     * @param key
     */
    public List<Object> hmget(String key,List<String> sub_keys)   {

        try {
            List<Object> result=new ArrayList<>();
            for (String o:sub_keys) {
                List<byte[]> ret=redisTemplate.execute((RedisCallback<List<byte[]>>) connection -> {
                    List<byte[]> r=connection.hMGet(key.getBytes(),o.getBytes());
                    return r;
                });
                for (byte[] b:ret){
                    result.add(b==null?null:new String(b));
                }
            }
            return result;
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
        return null;
    }

    public List<byte[]> hmget(String key,byte[]... sub_keys)   {

        try {
            List<byte[]> ret=redisTemplate.execute((RedisCallback<List<byte[]>>) connection -> {
                List<byte[]> r=connection.hMGet(key.getBytes(),sub_keys);
                return r;
            });
            return ret;
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
        return null;
    }



    public  void setMap(String key, Map<String,Object> obj,int nExpire) {
        Map<String,Object> map=new HashMap<>();
        map.putAll(obj);
        try {
            ObjectOutputStream oos = null;       //对象输出流
            ByteArrayOutputStream bos = null;    //内存缓冲流
            bos = new ByteArrayOutputStream();
            oos = new ObjectOutputStream(bos);
            oos.writeObject(map);
            byte[] bytes = bos.toByteArray();

            redisTemplate.execute((RedisCallback<Boolean>) connection -> {
                Boolean b=connection.set(key.getBytes(),bytes, Expiration.seconds(nExpire),RedisStringCommands.SetOption.UPSERT);
                return b;
            });
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
    }

    public  void setMap(String key, Map<String,Object> obj) {
        Map<String,Object> map=new HashMap<>();
        map.putAll(obj);
        try {
            ObjectOutputStream oos = null;       //对象输出流
            ByteArrayOutputStream bos = null;    //内存缓冲流
            bos = new ByteArrayOutputStream();
            oos = new ObjectOutputStream(bos);
            oos.writeObject(map);
            byte[] bytes = bos.toByteArray();

            redisTemplate.execute((RedisCallback<Boolean>) connection -> {
                Boolean b=connection.set(key.getBytes(),bytes);
                return b;
            });
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
    }

    public  Object getMap(String key) {
        try {
            Object object=null;
            byte[] result = redisTemplate.execute((RedisCallback<byte[]>) connection -> connection.get(key.getBytes()));
            if (result==null || result.length<=0){
                return object;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(result);// 创建ByteArrayInputStream对象
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);// 创建ObjectInputStream对象
            object = objectInputStream.readObject();// 从objectInputStream流中读取一个对象
            byteArrayInputStream.close();// 关闭输入流
            objectInputStream.close();// 关闭输入流
            return object;
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
        return null;
    }


    /***
     * 存储对象
     * @param key
     * @param obj
     * @param nExpire 过期标记
     * @throws Exception
     */
    public  void setObject(String key, Object obj,int nExpire) {
        try {
            ObjectOutputStream oos = null;       //对象输出流
            ByteArrayOutputStream bos = null;    //内存缓冲流
            bos = new ByteArrayOutputStream();
            oos = new ObjectOutputStream(bos);
            oos.writeObject(obj);
            byte[] bytes = bos.toByteArray();

            redisTemplate.execute((RedisCallback<Boolean>) connection -> {
                Boolean b=connection.set(key.getBytes(),bytes, Expiration.seconds(nExpire),RedisStringCommands.SetOption.UPSERT);
                return b;
            });
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
    }

    public  void setObjectII(String key, Object obj,int nExpire) {
        try {
            redisTemplate.opsForValue().set(key,obj,nExpire);
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
    }

    /***
     * 存储对象
     * @param key
     * @param obj
     * @throws Exception
     */
    public  void setObject(String key, Object obj) {
        try {
            ObjectOutputStream oos = null;       //对象输出流
            ByteArrayOutputStream bos = null;    //内存缓冲流
            bos = new ByteArrayOutputStream();
            oos = new ObjectOutputStream(bos);
            oos.writeObject(obj);
            byte[] bytes = bos.toByteArray();

            redisTemplate.execute((RedisCallback<Boolean>) connection -> {
                Boolean b=connection.set(key.getBytes(),bytes);
                return b;
            });
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
    }

    public  void setObjectII(String key, Object obj) {
        try {
            redisTemplate.opsForValue().set(key,obj);
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
    }
    /***
     * 获取对象
     * @param key
     * @return
     * @throws Exception
     */
    public  Object getObject(String key)  {
        try {
            Object object=null;
            byte[] result = redisTemplate.execute((RedisCallback<byte[]>) connection -> connection.get(key.getBytes()));
            if (result==null || result.length<=0){
                return object;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(result);// 创建ByteArrayInputStream对象
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);// 创建ObjectInputStream对象
            object = objectInputStream.readObject();// 从objectInputStream流中读取一个对象
            byteArrayInputStream.close();// 关闭输入流
            objectInputStream.close();// 关闭输入流
            return object;
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
        return null;
    }

    public  Object getObjectII(String key)  {
        try {
            return redisTemplate.opsForValue().get(key);
        }catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
        return null;
    }


    public Long  incrBy(String key){
        try {
            RedisAtomicLong entityIdCounter = new RedisAtomicLong(key, redisTemplate.getConnectionFactory());
            Long increment = entityIdCounter.getAndAdd(1);
            return increment;
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
        return null;
    }
    
    public Long  incr(String key){
        try {
            RedisAtomicLong entityIdCounter = new RedisAtomicLong(key, redisTemplate.getConnectionFactory());
            Long increment = entityIdCounter.getAndIncrement();
           return increment;
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
		return null;
    }
    public Boolean setnx(String key,String value) {
        try {
            RedisSerializer<String> serializer = redisTemplate.getStringSerializer();
            byte[] v = serializer.serialize(value);
            return  redisTemplate.getConnectionFactory().getConnection().setNX(key.getBytes(), v);
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
        return false;
    	
    }
    
    public Boolean expire(String key,Integer seconds) {
        try {
            return redisTemplate.expire(key,seconds,TimeUnit.SECONDS);
        } catch (Exception e){
            log.error("redis操作异常：{}",e);
        }
    	return false;
    }


    public Object byteToObject(byte[] bytes){
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);// 创建ByteArrayInputStream对象
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);// 创建ObjectInputStream对象
            Object object = objectInputStream.readObject();// 从objectInputStream流中读取一个对象
            byteArrayInputStream.close();// 关闭输入流
            objectInputStream.close();// 关闭输入流
            return object;
        }catch (Exception e){

        }
        return null;
    }

    public byte[] objectTobyte(Object obj){
        try {
            ObjectOutputStream oos = null;       //对象输出流
            ByteArrayOutputStream bos = null;    //内存缓冲流
            bos = new ByteArrayOutputStream();
            oos = new ObjectOutputStream(bos);
            oos.writeObject(obj);
            byte[] bytes = bos.toByteArray();
            return bytes;
        }catch (Exception e){

        }
        return null;
    }
}
