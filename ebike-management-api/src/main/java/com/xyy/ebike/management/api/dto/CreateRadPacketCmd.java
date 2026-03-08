package com.xyy.ebike.management.api.dto;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2023/05/22 15:50
 */
@Data
public class CreateRadPacketCmd extends BaseCmd {

    @NotEmpty
    private List<RedPackageCarCmd> list;
}
