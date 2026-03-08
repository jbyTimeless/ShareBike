package com.xyy.ebike.management.app.utils.gfence;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/15 11:28
 */
@Data
public class FenceJsonEntity {

    private Long version;

    private List<Fence> fence;


    @Data
    @Accessors(chain = true)
    public class Fence{
        private Integer mode;
        private Integer nodeNum;
        private List<Gps> nodes;
    }
}
