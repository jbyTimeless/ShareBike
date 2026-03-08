package com.xyy.ebike.management.api.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.dto.Query;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/1/13 14:37
 */
@Data
public class EmployeeTrackQuery extends Query {

    /**
     * pin
     */
    @NotBlank
    private String userPin;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime endTime;

}
