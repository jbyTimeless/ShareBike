package com.xyy.ebike.management.api.dto;

import lombok.Data;
import org.apache.poi.ss.formula.functions.T;

import java.util.List;


@Data
public class OldPageDTO<T> {

    private List<T> rows;

    private Long count;

}
