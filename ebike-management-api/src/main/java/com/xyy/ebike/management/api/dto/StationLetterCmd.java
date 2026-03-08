package com.xyy.ebike.management.api.dto;

import com.xyy.ebike.management.api.validation.DeleteGroup;
import com.xyy.ebike.management.api.validation.QueryGroup;
import com.xyy.ebike.management.api.validation.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2022/2/18 10:01
 */
@Data
public class StationLetterCmd extends BaseCmd {

    /**
     * 站内信id
     */
    @NotNull(groups = {UpdateGroup.class, DeleteGroup.class, QueryGroup.class})
    private Long id;

    /**
     * 消息标题
     */
    @NotBlank(groups = {QueryGroup.class})
    private String title;

    /**
     * 消息内容
     */
    @NotBlank(groups = {QueryGroup.class})
    private String content;

    /**
     * 1全部客户 2特定客户
     */
    @NotNull(groups = {QueryGroup.class})
    private Integer targetClient;

    /**
     * 特定租户ids
     */
    private List<String> tenantIds;

}
