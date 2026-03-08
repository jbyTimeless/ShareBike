package com.xyy.ebike.management.domain.query;

import com.xyy.dto.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/24 17:26
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CarTagRecordDomainPageQuery extends PageQuery {

    @NotNull
    private Long serviceId;

    private List<String> opPin;

    private String opName;

    private String opPhone;

    private List<String> cancelPin;

    private Boolean izHaveTask;

    private Integer typeId;

    private String carId;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private LocalDateTime cancelStartTime;

    private LocalDateTime cancelEndTime;


}
