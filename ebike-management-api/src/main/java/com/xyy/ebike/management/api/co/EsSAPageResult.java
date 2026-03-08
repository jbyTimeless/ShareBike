package com.xyy.ebike.management.api.co;

import lombok.Data;

import java.util.List;

@Data
public class EsSAPageResult<T> {
    protected long total;
    protected List<T> list;
    private List<Object> searchAfter;
    private int pageSize;
    private int pages;
    private List<Object> nextSearchAfter;
}
