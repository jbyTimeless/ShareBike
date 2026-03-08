package com.xyy.ebike.management.api.dto;

import lombok.Data;

import java.util.List;

/**
 * @author JIA BOYAN
 * 老982回传
 */
@Data
public class OldResult<T> {

    private String msg;

    private Integer code;

    private List<T> data;
}
