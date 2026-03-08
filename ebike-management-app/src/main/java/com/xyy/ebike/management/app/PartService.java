package com.xyy.ebike.management.app;

import com.xyy.ebike.management.api.dto.PartCmd;

import java.util.List;

/**
 * @Description
 * @Date 2021/12/21
 * @Created HTZ
 */
public interface PartService {
    Boolean insert(PartCmd partCmd);

    void batch(List<PartCmd> list);

    Boolean delete(PartCmd partCmd);
}
