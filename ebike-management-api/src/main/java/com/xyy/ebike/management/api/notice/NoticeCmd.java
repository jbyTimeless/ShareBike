package com.xyy.ebike.management.api.notice;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/16/17:35
 * @Description: des
 */
@Data
public class NoticeCmd extends Command {

    /**
     * 公告Id
     */
    @NotNull
    private Long id;
}
