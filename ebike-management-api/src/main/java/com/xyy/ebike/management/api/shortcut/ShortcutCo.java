package com.xyy.ebike.management.api.shortcut;

import lombok.Data;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/19/14:05
 * @Description: des
 */
@Data
public class ShortcutCo {

    private Long serviceId;

    private List<String> codes;

    private Boolean izDefault;
}
