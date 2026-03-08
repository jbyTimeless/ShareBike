package com.xyy.ebike.management.app.es.dto;

import lombok.Data;
import org.dromara.easyes.core.kernel.BaseEsMapper;

@Data
public class IndexInfo<T> {
    private BaseEsMapper<T> mapper;
    private Class<T> dtoClass;

    public IndexInfo(BaseEsMapper<T> mapper, Class<T> dtoClass) {
        this.mapper = mapper;
        this.dtoClass = dtoClass;
    }
}
