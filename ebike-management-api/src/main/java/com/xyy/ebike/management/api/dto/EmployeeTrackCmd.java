package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * <p>
 * 员工轨迹表
 * </p>
 *
 * @author liu'li'yi
 * @since 2021-12-06
 */
@Data
public class EmployeeTrackCmd extends Command {

    private static final long serialVersionUID = 1L;

    /**
     * 轨迹ID
     */
    private Long id;

    /**
     * 用户唯一标识
     */
    @NotBlank
    private String userPin;

    /**
     * 员工姓名
     */
    private String name;

    /**
     * 员工电话
     */
    private String phone;

    /**
     * 坐标点集合
     */
    @NotBlank
    private String pointList;

    /**
     * 操作日志
     */
    private Integer operationType;

    /**
     * 车辆编号 逗号分割
     */
    private List<String> carIds;


}
