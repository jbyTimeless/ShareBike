package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 下载任务
 *
 * @author wxd
 * @date 2021年11月1日19:39:02
 */
@Data
@Accessors(chain = true)
public class BillRecordAddCmd extends Command {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 服务区ID
     */
    private Long serviceId;

    /**
     * 文件名称
     */
    private String name;

    /**
     * 状态：0处理中，1处理成功，2处理失败
     */
    private Integer status;

    /**
     * 文件类型
     */
    private Integer fileType;

    /**
     * 完成时间
     */
    private LocalDateTime completeAt;

}
