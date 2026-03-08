package com.xyy.ebike.management.api.clientobject;


import lombok.Data;

import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/10/28 14:45
 */
@Data
public class RepairListCO{

    private String carModel;

    private List<RepairConfigCO> list;
}
