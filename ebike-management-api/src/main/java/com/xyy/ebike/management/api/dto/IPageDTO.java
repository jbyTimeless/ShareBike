package com.xyy.ebike.management.api.dto;


import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @Description 分页统一出参
 * @Author JIA BOYAN
 */
@Data
public class IPageDTO<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 总记录数
     */
    private Long total;

    private List<T> list;

}

