package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/6/1 15:13
 */
@Data
public class CarTagRecordBatchRemoveCmd extends Command {

    @NotNull
    private Long serviceId;

    private Long maintainAreaId;

    /**
     * 0 指定车辆打标（Excel） 1 指定车辆打标（商家端） 2 片区打标
     */
    @NotNull
    private Integer type;

    @NotNull
    private List<Integer> typeId;
    @NotNull
    private List<String> carIds;
    @NotNull
    private Boolean hasAll;
}
