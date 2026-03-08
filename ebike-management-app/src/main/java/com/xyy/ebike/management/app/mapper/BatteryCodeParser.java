package com.xyy.ebike.management.app.mapper;

/**
 * @author JIA BOYAN
 * 电池编码解析器
 */
//@Data
//@Component
public class BatteryCodeParser {
//    private String productCode;
//    private String materialSystem;
//
//    private Integer voltageLevel;
//    private Integer capacityLevel;
//
//    private Integer cellCount;
//    private String manufacturerCode;
//    private String productionYearCode; // TL in example
//    private int productionMonth;
//    private int productionDay;
//    private String productionLineNo;

//    public void parseBatteryCode(String batteryCode) {
//        Assert.notNull(batteryCode, MsgCodeEnum.EXCEPTION, "电池编码不能为空");
//        if (batteryCode.length() < 24) {
//            throw new IllegalArgumentException("电池编码格式错误，长度不足24位");
//        }
//
//        this.productCode = batteryCode.substring(0, 2);
//        this.materialSystem = batteryCode.substring(2, 3);
//        this.voltageLevel = Integer.parseInt(batteryCode.substring(3, 6).replaceFirst("^0+", ""));
//        this.capacityLevel = Integer.parseInt(batteryCode.substring(6, 9).replaceFirst("^0+", ""));
//        this.cellCount = Integer.parseInt(batteryCode.substring(9, 11).replaceFirst("^0+", ""));
//
//        this.manufacturerCode = batteryCode.substring(11, 15);
//
//        this.productionYearCode = batteryCode.substring(15, 17);
//
//        this.productionMonth = Integer.parseInt(batteryCode.substring(17, 19));
//
//        this.productionDay = Integer.parseInt(batteryCode.substring(19, 21));
//
//        this.productionLineNo = batteryCode.substring(21, 24);
//    }


    public static Integer parseBatteryType(String batteryCode){
        Integer voltageLevel = null;
        Integer capacityLevel = null;
        try {
            voltageLevel = getVoltageLevelByBatteryCode(batteryCode);
            capacityLevel = getCapacityLevelByBatteryCode(batteryCode);
        } catch (Exception e) {
            return 0;
        }
        return parseBatteryType(voltageLevel,capacityLevel);
    }

    public static Integer parseBatteryType(Integer voltageLevel, Integer capacityLevel){

        if (voltageLevel == null || capacityLevel == null) {
            return 0;
        }

        //todo 电池编辑逻辑
        if (voltageLevel == 48) {
            if (capacityLevel == 30) return 1;
            if (capacityLevel >= 45 && capacityLevel <= 55) return 2;
        } else if (voltageLevel == 60) {
            if (capacityLevel >= 45 && capacityLevel <= 55) return 3;
        } else if (voltageLevel == 72) {
            return 4;
        }
        return 0;
    }

    public static Integer getVoltageLevelByBatteryCode(String batteryCode){
        return Integer.parseInt(batteryCode.substring(3, 6).replaceFirst("^0+", ""));
    }

    public static Integer getCapacityLevelByBatteryCode(String batteryCode){
        return Integer.parseInt(batteryCode.substring(6, 9).replaceFirst("^0+", ""));
    }



    public static void main(String[] args) {
        String devId="BT107204524JKTL250508001";
        System.out.println(parseBatteryType(devId));

    }

}