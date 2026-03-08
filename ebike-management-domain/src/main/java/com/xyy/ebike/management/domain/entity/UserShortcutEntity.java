package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/19/11:23
 * @Description: des
 */
@Data
public class UserShortcutEntity extends BaseEntity{

    private Long id;

    private Long userId;

    private Long serviceId;

    private List<String> codes;

    private Boolean izDefault;
}
