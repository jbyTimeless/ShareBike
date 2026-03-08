package com.xyy.ebike.management.common.utils;

/**
 * 自增执行器
 *
 * @param <T>
 */
public interface IdGenerator<T> {
    /**
     * 生成下一个id并返回。
     *
     * @return 返回新的id.
     */
    public T next();

}
