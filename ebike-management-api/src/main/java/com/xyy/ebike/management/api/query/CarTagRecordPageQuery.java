package com.xyy.ebike.management.api.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.xyy.dto.PageQuery;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/5/23 17:31
 */
@Data
public class CarTagRecordPageQuery extends PageQuery {

    @NotNull
    private Long serviceId;

    private String opName;

    private String opPhone;

    /**
     * 取消标记人
     */
    private String cancelOpName;

    private Integer tagTypeId;

    private String tagName;

    private String carId;

    /**
     * 是否生成自动任务
     */
    private Boolean izHaveTask;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime cancelStartTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime cancelEndTime;

    public String getOpPhone(){
        if (StringUtils.isEmpty(opPhone)){
            return null;
        }
        return  opPhone.startsWith("+86-")? opPhone : "+86-"+opPhone ;
    }
}
