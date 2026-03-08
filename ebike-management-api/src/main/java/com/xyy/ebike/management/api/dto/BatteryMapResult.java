package com.xyy.ebike.management.api.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class BatteryMapResult<T> implements Serializable {
    private List<T> list;
}
