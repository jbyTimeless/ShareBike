package com.xyy.ebike.management.api.query;

import lombok.Data;

import java.io.Serializable;

/**
 * @Description 查询基类
 * @Author 余孛
 * @Date 2022/4/28 10:26
 */
@Data
public class BaseQuery implements Serializable {

    /**
     * 页码
     */
    private int pageNum = 1;
    /**
     * 每页数量
     */
    private int pageSize = 10;
}
