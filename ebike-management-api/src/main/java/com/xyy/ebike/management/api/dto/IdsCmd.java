package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 主键实体类
 *
 * @author wxd
 * @date 2021年12月20日14:05:37
 */
@Data
@Accessors(chain = true)
public class IdsCmd extends Command {

    private static final long serialVersionUID = 1L;

    @NotEmpty
    private List<Long> ids;

}
