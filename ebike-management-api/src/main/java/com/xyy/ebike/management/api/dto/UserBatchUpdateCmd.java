package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Size;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/09/9:56
 * @Description: des
 */
@Setter
@Getter
public class UserBatchUpdateCmd extends Command {

    /**
     * 操作的用户列表
     */
    @Size(min = 1, message = "至少选择一条数据")
    private List<String> pins;

    /**
     * 操作类型 1 启用   2 禁用  3 删除
     */
    private Integer type;
}
