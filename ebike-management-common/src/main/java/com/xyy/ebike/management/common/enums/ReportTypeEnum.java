package com.xyy.ebike.management.common.enums;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/6/28 9:35
 */
public enum ReportTypeEnum {

    //位置信息
    LocationReport("info"),
    //租车
    RentReport("rent"),
    //还车
    ReturnReport("return"),
    //上架
    OnCmd("on"),
    //下架
    DownCmd("down"),
    //企业基本信息接口
    BaseInfoCompany("baseInfoCompany"),
    //运营区域基本信息
    BaseInfoRegion("baseInfoRegion"),
    //车辆基本信息
    BaseInfoBicycle("baseInfoBicycle"),
    //车辆动态信息
    PositionBicycle("positionBicycle"),
    //停车区域信息
    BaseInfoArea("baseInfoArea"),
    //订单信息
    OrderBicycle("orderBicycle"),
    //车辆投放信息接口
    PlaceBicycle("placeBicycle"),
    //玫瑰之约数据上报
    MeiGuiItinerary("meiGuiItinerary"),
    ;

    private String reportType;

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    ReportTypeEnum(String reportType) {
        this.reportType = reportType;
    }
}
