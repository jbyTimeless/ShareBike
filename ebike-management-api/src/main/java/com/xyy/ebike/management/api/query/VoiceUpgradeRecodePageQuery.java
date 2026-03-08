package com.xyy.ebike.management.api.query;

import com.xyy.dto.PageQuery;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/13 11:30
 */
@Data
public class VoiceUpgradeRecodePageQuery extends PageQuery {

    @NotNull
    private Long configId;
}
