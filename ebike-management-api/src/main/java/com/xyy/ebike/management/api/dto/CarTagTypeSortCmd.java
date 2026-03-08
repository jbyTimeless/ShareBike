package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/23 14:56
 */
@Data
public class CarTagTypeSortCmd extends Command {

    private List<Integer> idSort;

}
