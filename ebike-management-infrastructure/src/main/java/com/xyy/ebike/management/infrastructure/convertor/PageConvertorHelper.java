package com.xyy.ebike.management.infrastructure.convertor;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xyy.common.utils.ConvertorHelper;
import com.xyy.dto.PageDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2021/9/16 7:29 下午
 */
public abstract class PageConvertorHelper {


    public static <T, R> PageDTO<R> apply(Page<T> page, Function<T, R> function) {
        if (page == null || function == null) {
            return null;
        }
        PageDTO<R> p = new PageDTO<>();
        p.setCount(page.getTotal());
        p.setPageSize((int) page.getSize());
        p.setPageNum((int) page.getCurrent());
        p.setSearchCount(page.isSearchCount());
        List<T> records = page.getRecords();
        if (records != null) {
            p.setList(records.stream().map(function).collect(Collectors.toList()));
        }
        return p;
    }

    public static <T, R> PageDTO<T> convert(Page<R> page, Class<T> clazz) {
        if (page == null || clazz == null) {
            return null;
        }
        PageDTO<T> p = new PageDTO<>();
        p.setCount(page.getTotal());
        p.setPageSize((int) page.getSize());
        p.setPageNum((int) page.getCurrent());
        p.setSearchCount(page.isSearchCount());
        List<R> records = page.getRecords();
        if (records != null) {
            ArrayList<T> list = new ArrayList<>();
            records.stream().forEach(r -> {
                list.add(ConvertorHelper.copyProperties(r, clazz));
            });
            p.setList(list);
        }
        return p;
    }
}
