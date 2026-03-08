package com.xyy.ebike.management.api.co;


import lombok.Data;

@Data
public class CabinetSimpleCo {


    //dev_id主编编号
    private String mainBoardNo;

    /**
     * 柜子经度
     */
    private String longitude;

    /**
     * 柜子纬度
     */
    private String latitude;

}
