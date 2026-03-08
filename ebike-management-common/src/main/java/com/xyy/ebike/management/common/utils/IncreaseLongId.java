package com.xyy.ebike.management.common.utils;

import java.util.concurrent.atomic.AtomicLong;

/**
 * long 类型的自增长ID生成类，支持多线程。
 *
 * @author msdx
 */
public class IncreaseLongId implements IdGenerator<Long> {
    private AtomicLong id;

    protected IncreaseLongId() {
        id = new AtomicLong();
    }

    public IncreaseLongId(long initialId) {
        id = new AtomicLong(initialId);
    }

    @Override
    public Long next() {
        return id.incrementAndGet();
    }

    public static void main(String[] args) {
        IdGenerator<Long> longIdGenerator = new IncreaseLongId(12);
        Long next = longIdGenerator.next();
        System.out.println(next);
    }
}