package com.xyy.ebike.management.app.utils;

import com.xyy.ebike.management.common.utils.StringUtils;
import com.xyy.ebike.management.domain.gateway.VoltagePlanGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.xyy.ebike.management.common.constant.BatteryTypeConstant.*;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/11/10 17:34
 */
@Component
public class BatteryTypeCompute {

    @Autowired
    private VoltagePlanGateway voltagePlanGateway;

    private static final Double ZERO = 0.0;
    private static final Double ONE_HUNDRED = 100.0;

    public Double batteryType4cellNum(String type, Integer voltage) {
        // 单位变为v
        Integer temp = voltage;
        Double newVoltage = voltage / 1000D;
        if(StringUtils.isNotEmpty(type)){
            type = type.toUpperCase();
        }
        switch (type) {
            // 星恒4814 20摄氏度 8A
            case XH_4814_20: {
                if (newVoltage < 39) {
                    return ZERO;
                } else if (newVoltage < 42.72) {
                    return (0.002327253 * Math.pow(newVoltage, 2) - 0.178566106 * newVoltage + 3.434750486) * 100;
                } else if (newVoltage < 52.20) {
                    return (0.0000514789 * Math.pow(newVoltage, 3) - 0.005120385 * Math.pow(newVoltage, 2) + 0.241923471 * newVoltage - 4.977783815) * 100;
                } else {
                    return ONE_HUNDRED;
                }

            }
            case XINGHENG_4812_20: // 星恒4812_20摄氏度
                if (newVoltage < 45) {
                    return ZERO;
                } else if (newVoltage >= 45 && newVoltage < 46.2) {
                    return 0.2713 * Math.pow(newVoltage, 2) - 22.105 * newVoltage + 451.03;
                } else if (newVoltage >= 46.2 && newVoltage <= 49) {
                    return 3.9544 * Math.pow(newVoltage, 2) - 360.49 * newVoltage + 8223.7;
                } else if (newVoltage > 49 && newVoltage <= 50.72) {
                    return 20.195 * newVoltage - 935.65;
                } else if (newVoltage >= 50.72 && newVoltage <= 52.33) {
                    return -4.8459 * Math.pow(newVoltage, 2) + 505.31 * newVoltage - 13074;
                } else {
                    return ONE_HUNDRED;
                }
            case WOTAITONG_48V_18AH: // 沃泰通48V18Ah电池

                if (newVoltage < 40.3) {
                    return ZERO;
                } else if (newVoltage >= 40.3 && newVoltage < 50.543) {
                    return 0.0082 * Math.pow(newVoltage, 3) - 1.0359 * Math.pow(newVoltage, 2) + 43.881 * newVoltage - 621.07;
                } else if (newVoltage >= 50.543 && newVoltage < 52.976) {
                    return 12.949 * Math.pow(newVoltage, 2) - 1309 * newVoltage + 33093;
                } else if (newVoltage >= 52.976 && newVoltage < 52.981) {
                    return 262.49 * newVoltage - 13810;
                } else {
                    return ONE_HUNDRED;
                }

            case HC4820: // 慧橙4820电池方案

                if (newVoltage < 48) {
                    return ZERO;
                } else if (newVoltage < 51.2) {
                    return 1.5625 * newVoltage - 75;
                } else if (newVoltage < 53.7) {
                    return 3.626339959 * Math.pow(newVoltage, 3) - 551.6503959 * Math.pow(newVoltage, 2) + 27973.35298 * newVoltage - 472830.3554;
                } else {
                    return ONE_HUNDRED;
                }

            case HC4821: // 慧橙4821电池方案

                if (newVoltage > 49.2 && newVoltage < 50.8) { // 电量小于47 直接返回0
                    return -19.783 * newVoltage * newVoltage + 2008.3 * newVoltage - 50867; // 慧橙电池拟合
                } else if (newVoltage > 47 && newVoltage <= 49.2) {
                    return 7.3334 * newVoltage * newVoltage - 686.9 * newVoltage + 16090; // 慧橙电池拟合
                } else if (newVoltage <= 47) {
                    return ZERO;
                } else {
                    return ONE_HUNDRED;
                }

            case ZN_48V: // 48v-卓能

                if (newVoltage < 45) { // 电量小于45 直接返回0
                    return ZERO;
                }
                return 5.1017 * newVoltage * newVoltage - 457.84 * newVoltage + 10275; // 卓能电池拟合公式


            case ZN_48V14A_SUMMER: // 卓能48v-夏-动态

                if (newVoltage <= 40) {
                    return ZERO;
                } else if (newVoltage <= 44.75) {
                    return 2.1026 * newVoltage - 84.104;
                } else if (newVoltage <= 45.8) {
                    return 9.0009 * newVoltage - 392.84;
                } else if (newVoltage <= 47.31) {
                    return 2.8866 * Math.pow(newVoltage, 3) - 376.08 * Math.pow(newVoltage, 2) + 16293 * newVoltage - 234638;
                } else if (newVoltage <= 48.267) {
                    return 10.471 * newVoltage - 405.41;
                } else {
                    return ONE_HUNDRED;
                }

            case ZN_48V14A_SUMMER_S: // 卓能48v-夏-静态

                if (newVoltage <= 46.819) {
                    return ZERO;
                } else if (newVoltage < 49.249) {
                    return 5.303 * newVoltage * newVoltage - 497.69 * newVoltage + 11677;
                } else if (newVoltage < 49.376) {
                    return 154.01 * newVoltage - 7554;
                } else if (newVoltage < 49.844) {
                    return 42.517 * newVoltage - 2049.7;
                } else if (newVoltage < 50.185) {
                    return 87.977 * newVoltage - 4315.1;
                } else {
                    return ONE_HUNDRED;
                }

            case ZN_48V24A: // 星恒48v24a

                if (newVoltage <= 48) {
                    return ZERO;
                } else if (newVoltage < 54) {
                    return -0.3841 * Math.pow(newVoltage, 3) + 58.601 * Math.pow(newVoltage, 2) - 2960.1 * newVoltage + 49545;
                } else {
                    return ONE_HUNDRED;
                }

            case RC_4821: // 蕊驰4821

                if (newVoltage <= 49.2) {
                    return ZERO;
                } else if (newVoltage < 53) {
                    return 2.6385 * newVoltage - 129.82;
                } else if (newVoltage < 54.12) {
                    return 8.8496 * newVoltage - 458.94;
                } else if (newVoltage < 56) {
                    return -18.439 * Math.pow(newVoltage, 2) + 2066.6 * newVoltage - 57818;
                } else if (newVoltage < 58.3) {
                    return 4.1667 * newVoltage - 143.33;
                } else {
                    return ONE_HUNDRED;
                }

            case RC_4821_20_DYNAMIC:

                if (newVoltage < 40.04) {
                    return ZERO;
                } else if (newVoltage < 48.17) {
                    return 1.23 * newVoltage - 49.25;
                } else if (newVoltage < 50.57) {
                    return 2.41442618 * Math.pow(newVoltage, 3) - 342.7906777 * Math.pow(newVoltage, 2) + 16219.12661 * newVoltage - 255734.3227;
                } else if (newVoltage < 50.82) {
                    return 40 * newVoltage - 1942.8;
                } else if (newVoltage < 53.08) {
                    return 4.4248 * newVoltage - 134.87;
                } else {
                    return ONE_HUNDRED;
                }

            case RC_4821_20_STATIC:

                if (newVoltage < 49.45) {
                    return ZERO;
                } else if (newVoltage < 51.64) {
                    return 4.5662 * newVoltage - 225.8;
                } else if (newVoltage < 52.55) {
                    return 20.169 * Math.pow(newVoltage, 2) - 2079.4 * newVoltage + 53607;
                } else if (newVoltage < 53.17) {
                    return 655.74744140 * Math.pow(newVoltage, 3) - 104021.9217 * Math.pow(newVoltage, 2) + 5500370.2270 * newVoltage - 96947701.1900;
                } else if (newVoltage < 53.22) {
                    return 400.0 * newVoltage - 21198;
                } else if (newVoltage < 55.76) {
                    return 3.937 * newVoltage - 119.53;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4826: // 芯合4826

                if (newVoltage < 38.736) {
                    return ZERO;
                } else if (newVoltage >= 38.736 && newVoltage < 43.434) {
                    return 0.1843 * Math.pow(newVoltage, 2) - 14.333 * newVoltage + 279.74;
                } else if (newVoltage >= 43.434 && newVoltage < 47.071) {
                    return 3.7823 * Math.pow(newVoltage, 2) - 330.04 * newVoltage + 7207;
                } else if (newVoltage >= 47.071 && newVoltage < 53.649) {
                    return 7.379 * newVoltage - 294.16;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4820: // 星恒4820

                if (newVoltage < 36.6) {
                    return ZERO;
                } else if (newVoltage < 47.576) {
                    return 0.012441072 * Math.pow(newVoltage, 3) - 1.45187084 * Math.pow(newVoltage, 2) + 56.77620584 * newVoltage - 743.1441676;
                } else if (newVoltage < 52.893) {
                    return 0.405265609 * Math.pow(newVoltage, 4) - 81.64777922 * Math.pow(newVoltage, 3) + 6167.390435 * Math.pow(newVoltage, 2) - 206997.6298 * newVoltage + 2604504.084;
                } else if (newVoltage < 54.229) {
                    return 2.842034198 * Math.pow(newVoltage, 3) - 462.0753204 * Math.pow(newVoltage, 2) + 25044.9406 * newVoltage - 452433.8266;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4814: // 星恒4814

                if (newVoltage < 38.9441) {
                    return ZERO;
                } else if (newVoltage < 44.3287) {
                    return 1.0019 * newVoltage - 38.593;
                } else if (newVoltage < 52.7267) {
                    return 9.9381 * newVoltage - 439.05;
                } else if (newVoltage < 54.106) {
                    return 10.218 * newVoltage - 452.36;
                } else {
                    return ONE_HUNDRED;
                }

            case DH_4826: // 逗哈4826电压拟合

                if (newVoltage < 40.05) {
                    return ZERO;
                } else if (newVoltage < 43.04) {
                    return 0.4401 * Math.pow(newVoltage, 2) - 34.845 * newVoltage + 690.1;
                } else if (newVoltage < 44.51) {
                    return 2.9199 * Math.pow(newVoltage, 2) - 246.11 * newVoltage + 5189.6;
                } else if (newVoltage < 53.19) {
                    return 0.1322 * Math.pow(newVoltage, 3) - 20.142 * Math.pow(newVoltage, 2) + 1028.6 * newVoltage - 17518;
                } else {
                    return ONE_HUNDRED;
                }

            case TIELI_48V: // 铁锂48V

                if (newVoltage < 40) {
                    return ZERO;
                } else if (newVoltage < 49.629) {
                    return 0.9028 * newVoltage - 38.237;
                } else if (newVoltage < 52.272) {
                    return 1.5061 * Math.pow(newVoltage, 3) - 215.2 * Math.pow(newVoltage, 2) + 10230 * newVoltage - 161750;
                } else if (newVoltage < 52.618) {
                    return 99.0;
                } else {
                    return ONE_HUNDRED;
                }

            case ZT_5120: // 智泰51.2v20Ah

                if (newVoltage < 44.55) {
                    return ZERO;
                } else if (newVoltage < 51.27) {
                    return 1.4881 * newVoltage - 66.295;
                } else if (newVoltage < 52.43) {
                    return 17.226 * newVoltage - 873.34;
                } else if (newVoltage < 53.20) {
                    return -70.753 * Math.pow(newVoltage, 2) + 7528.1 * newVoltage - 200177;
                } else if (newVoltage < 53.35) {
                    return -1411.91 * Math.pow(newVoltage, 2) + 150641.50 * newVoltage - 4018016.27;
                } else {
                    return ONE_HUNDRED;
                }

            case HJ_02002: // 合佳HJ02002 48V15Ah电压公式

                if (newVoltage < 40.12) {
                    return ZERO;
                } else if (newVoltage < 43.28) {
                    return 1.1789 * Math.pow(newVoltage, 2) - 95.423 * newVoltage + 1932.9;
                } else if (newVoltage < 52.19) {
                    return -0.7873 * Math.pow(newVoltage, 2) + 85.048 * newVoltage - 2195.4;
                } else {
                    return ONE_HUNDRED;
                }

            case DEYA_48V: // 德亚48V

                if (newVoltage < 40) {
                    return ZERO;
                } else if (newVoltage < 45.4) {
                    return 0.1804 * Math.pow(newVoltage, 2) - 14.519 * newVoltage + 292.38;
                } else if (newVoltage < 46.204) {
                    return 5.9332 * newVoltage - 264.33;
                } else if (newVoltage < 48.48) {
                    return 3.9223 * Math.pow(newVoltage, 3) - 540.96 * Math.pow(newVoltage, 2) + 24879 * newVoltage - 381538;
                } else if (newVoltage < 48.517) {
                    return 218.64 * newVoltage - 10508.77;
                } else if (newVoltage < 48.608) {
                    return 99.0;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4812: // 星恒4812

                if (newVoltage < 39) {
                    return ZERO;
                } else if (newVoltage < 42.85) {
                    return 0.2632 * Math.pow(newVoltage, 2) - 20.336 * newVoltage + 393.96;
                } else if (newVoltage < 45.46) {
                    return 2.1329 * Math.pow(newVoltage, 2) - 179.17 * newVoltage + 3766.7;
                } else if (newVoltage < 47.54) {
                    return -0.8882 * Math.pow(newVoltage, 2) + 90.904 * newVoltage - 2267.7;
                } else if (newVoltage < 50.05) {
                    return 0.7015 * Math.pow(newVoltage, 2) - 56.176 * newVoltage + 1131.5;
                } else if (newVoltage < 52.93) {
                    return -2.4829 * Math.pow(newVoltage, 2) + 263.96 * newVoltage - 6915.3;
                } else {
                    return ONE_HUNDRED;
                }

            case CJ_4820: // 昌进4820

                if (newVoltage < 39.223) {
                    return ZERO;
                } else if (newVoltage < 43.813) {
                    return 0.3652 * Math.pow(newVoltage, 3) - 44.163 * Math.pow(newVoltage, 2) + 1781 * newVoltage - 23950;
                } else if (newVoltage < 48.356) {
                    return -1.8096 * Math.pow(newVoltage, 2) + 178.96 * newVoltage - 4347.8;
                } else if (newVoltage < 52.365) {
                    return -0.5409 * Math.pow(newVoltage, 2) + 60.44 * newVoltage - 1582.8;
                } else {
                    return ONE_HUNDRED;
                }

            case HC_4823: // 慧橙4823

                if (newVoltage < 38) {
                    return ZERO;
                } else if (newVoltage < 49.505) {
                    return 0.113 * Math.pow(newVoltage, 2) - 8.6374 * newVoltage + 168.52;
                } else if (newVoltage < 51.8097) {
                    return 15.834 * Math.pow(newVoltage, 2) - 1575.2 * newVoltage + 39198;
                } else if (newVoltage < 51.8673) {
                    return -1324.64 * Math.pow(newVoltage, 2) + 137420.16 * newVoltage - 3563946.37;
                } else {
                    return ONE_HUNDRED;
                }

            case TN_4820: // 天能48V

                if (newVoltage < 40) {
                    return ZERO;
                } else if (newVoltage < 43.794) {
                    return 0.268 * Math.pow(newVoltage, 2) - 20.742 * newVoltage + 401.54;
                } else if (newVoltage < 51.599) {
                    return 0.5748 * Math.pow(newVoltage, 2) - 44.051 * newVoltage + 836.61;
                } else if (newVoltage < 52.454) {
                    return -3.6473 * Math.pow(newVoltage, 2) + 385.98 * newVoltage - 10112;
                } else if (newVoltage < 53) {
                    return 99.0;
                } else {
                    return ONE_HUNDRED;
                }

            case DY_4816: // 德亚4816(51.2v)

                if (newVoltage < 43.8) {
                    return ZERO;
                } else if (newVoltage < 48.15) {
                    return 0.3034 * Math.pow(newVoltage, 2) - 25.351 * newVoltage + 529.68;
                } else if (newVoltage < 49.05) {
                    return -8.2667 * Math.pow(newVoltage, 2) + 817.24 * newVoltage - 20170;
                } else if (newVoltage < 49.4) {
                    return 90.91 * newVoltage - 4427.3;
                } else if (newVoltage < 50.1) {
                    return 37.842 * Math.pow(newVoltage, 2) - 3705 * newVoltage + 90735;
                } else if (newVoltage < 51.1) {
                    return 7.5833 * newVoltage - 288.27;
                } else {
                    return ONE_HUNDRED;
                }

            case TN_4815: // 天能4815

                if (newVoltage < 42.000) {
                    return ZERO;
                } else if (newVoltage < 44.96) {
                    return 1.8949 * Math.pow(newVoltage, 2) - 158.36 * newVoltage + 3310.1;
                } else if (newVoltage < 47.39) {
                    return -2.3383 * Math.pow(newVoltage, 2) + 233.6 * newVoltage - 5756.9;
                } else if (newVoltage < 52.71) {
                    return -0.3522 * Math.pow(newVoltage, 2) + 42.307 * newVoltage - 1152;
                } else {
                    return ONE_HUNDRED;
                }

            case YD_4820: // 雅迪4820

                if (newVoltage < 48.1) {
                    return ZERO;
                } else if (newVoltage < 51.19) {
                    return 1.5625 * newVoltage - 75;
                } else if (newVoltage < 52.89) {
                    return 4.0248 * Math.pow(newVoltage, 2) - 392.76 * newVoltage + 9563;
                } else if (newVoltage < 53.21) {
                    return 125 * Math.pow(newVoltage, 2) - 13198 * newVoltage + 348423.7;
                } else if (newVoltage < 53.49) {
                    return 100.0 * newVoltage - 5250;
                } else {
                    return ONE_HUNDRED;
                }

            case CM_36V: // 创目36V

                if (newVoltage < 31.50) {
                    return ZERO;
                } else if (newVoltage < 33.326) {
                    return 1.2088 * Math.pow(newVoltage, 2) - 76.575 * newVoltage + 1214.1;
                } else if (newVoltage < 35.722) {
                    return 5.593 * Math.pow(newVoltage, 2) - 367.77 * newVoltage + 6049.2;
                } else if (newVoltage < 40.80) {
                    return -1.0393 * Math.pow(newVoltage, 2) + 89.422 * newVoltage - 1819;
                } else {
                    return ONE_HUNDRED;
                }

            case JX_4820: // 金鑫4820

                if (newVoltage < 44.356) {
                    return ZERO;
                } else if (newVoltage < 49.974) {
                    return 0.0489 * Math.pow(newVoltage, 3) - 6.7425 * Math.pow(newVoltage, 2) + 310.19 * newVoltage - 4758.5;
                } else if (newVoltage < 51.787) {
                    return 8.432 * Math.pow(newVoltage, 3) - 1279.7628 * Math.pow(newVoltage, 2) + 64757.4171 * newVoltage - 1092456.8045;
                } else if (newVoltage < 52.534) {
                    return 135.2453 * Math.pow(newVoltage, 3) - 21197.5898 * Math.pow(newVoltage, 2) + 1107490.8965 * newVoltage - 19287752.5513;
                } else if (newVoltage < 52.632) {
                    return 928.25759 * Math.pow(newVoltage, 2) - 97444.62424 * newVoltage + 2557413.16051;
                } else if (newVoltage < 52.808) {
                    return 99.0;
                } else {
                    return ONE_HUNDRED;
                }

            case WP_4820: // 沃鹏4820

                if (newVoltage < 36.48) {
                    return ZERO;
                } else if (newVoltage < 43.62) {
                    return 0.3297 * Math.pow(newVoltage, 2) - 23.846 * newVoltage + 432.51;
                } else if (newVoltage < 51.58) {
                    return -0.2985 * Math.pow(newVoltage, 2) + 37.638 * newVoltage - 1053.9;
                } else if (newVoltage < 52.62) {
                    return -4.5167 * Math.pow(newVoltage, 2) + 475.78 * newVoltage - 12430;
                } else {
                    return ONE_HUNDRED;
                }

            case JW_4814_WINTER_10: // 捷为4814冬季10度

                if (newVoltage < 42.46) {
                    return ZERO;
                } else if (newVoltage < 51.4) {
                    return 11.186 * newVoltage - 474.95;
                } else {
                    return ONE_HUNDRED;
                }

            case JW_4814_WINTER_BELOW_ZERO_5: // 捷为4814冬季-5度

                if (newVoltage < 42.12) {
                    return ZERO;
                } else if (newVoltage < 49.9) {
                    return 12.857 * newVoltage - 541.55;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4814_NEW_WINTER: // 星恒新4814冬季

                if (newVoltage < 38.81) {
                    return ZERO;
                } else if (newVoltage < 42.60) {
                    return 0.8689 * Math.pow(newVoltage, 2) - 68.485 * newVoltage + 1350.8;
                } else if (newVoltage < 45.91) {
                    return -0.1163 * Math.pow(newVoltage, 2) + 20.814 * newVoltage - 666.44;
                } else if (newVoltage < 49.4) {
                    return -2.3202 * Math.pow(newVoltage, 3) + 332.82 * Math.pow(newVoltage, 2) - 15891 * newVoltage + 252624;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4814_NEW_SUMMER: // 星恒新4814夏季

                if (newVoltage < 39.2) {
                    return ZERO;
                } else if (newVoltage < 42.90) {
                    return 0.2803 * Math.pow(newVoltage, 2) - 21.734 * newVoltage + 422.45;
                } else if (newVoltage < 46.75) {
                    return -0.8382 * Math.pow(newVoltage, 3) + 113.33 * Math.pow(newVoltage, 2) - 5096.1 * newVoltage + 76235.5;
                } else if (newVoltage < 52.90) {
                    return -0.3793 * Math.pow(newVoltage, 3) + 56.33 * Math.pow(newVoltage, 2) - 2775.4 * newVoltage + 45433;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4814_1833: // 星恒4814(13芯单芯方案)

                if (newVoltage < 38.7) {
                    return ZERO;
                } else if (newVoltage < 44.5) {
                    return 0.2267 * Math.pow(newVoltage, 2) - 17.6 * newVoltage + 342.72;
                } else if (newVoltage < 49.56) {
                    return -0.2548 * Math.pow(newVoltage, 2) + 33.334 * newVoltage - 969.55;
                } else if (newVoltage < 52.28) {
                    return 1.5101 * Math.pow(newVoltage, 2) - 142.91 * newVoltage + 3434.2;
                } else if (newVoltage < 53.4) {
                    return -2.8039 * Math.pow(newVoltage, 2) + 303.85 * newVoltage - 8131;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4814_52: // 星恒4814(52.27v)

                if (newVoltage < 39.315) {
                    return ZERO;
                } else if (newVoltage < 42.64) {
                    return 0.2327 * Math.pow(newVoltage, 2) - 17.857 * newVoltage + 343.48;
                } else if (newVoltage < 45.49) {
                    return 2.1529 * Math.pow(newVoltage, 2) - 180.98 * newVoltage + 3807.6;
                } else if (newVoltage < 51.28) {
                    return 0.6632 * Math.pow(newVoltage, 2) - 53.365 * newVoltage + 1085.6;
                } else if (newVoltage < 52.76) {
                    return -2.294 * Math.pow(newVoltage, 2) + 244.06 * newVoltage - 6391.4;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4814_10: // 星恒4814 10度

                if (newVoltage < 38.6) {
                    return ZERO;
                } else if (newVoltage < 42.45) {
                    return 0.2982 * Math.pow(newVoltage, 2) - 22.562 * newVoltage + 427.27;
                } else if (newVoltage < 46.7) {
                    return -0.5681 * Math.pow(newVoltage, 3) + 76.205 * Math.pow(newVoltage, 2) - 3395.9 * newVoltage + 50298;
                } else if (newVoltage < 48.06) {
                    return 11.087 * newVoltage - 473.47;
                } else if (newVoltage < 51.4) {
                    return -2.0756 * Math.pow(newVoltage, 2) + 219.71 * newVoltage - 5706.7;
                } else {
                    return ONE_HUNDRED;
                }

            case HSD_4820: // 海四达4820

                if (newVoltage < 40) {
                    return ZERO;
                } else if (newVoltage < 46.31) {
                    return 0.0407 * Math.pow(newVoltage, 3) - 4.9056 * Math.pow(newVoltage, 2) + 197.44 * newVoltage - 2651.4;
                } else if (newVoltage < 48.59) {
                    return 4.4904 * Math.pow(newVoltage, 2) - 412.94 * newVoltage + 9507.6;
                } else if (newVoltage < 52) {
                    return -5.3297 * Math.pow(newVoltage, 2) + 552.95 * newVoltage - 14241;
                } else {
                    return ONE_HUNDRED;
                }

            case ZN_4820_10: // 卓能4820 10度

                if (newVoltage < 40) {
                    return ZERO;
                } else if (newVoltage < 45.45) {
                    return 2.6316 * newVoltage - 108.95;
                } else if (newVoltage < 49) {
                    return 24.015 * Math.pow(newVoltage, 3) - 3339 * Math.pow(newVoltage, 2) + 154759 * newVoltage - 2391096;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4814_0: // 星恒4814 0度

                if (newVoltage < 40.5) {
                    return ZERO;
                } else if (newVoltage < 45.4) {
                    return 0.1831 * Math.pow(newVoltage, 3) - 23.283 * Math.pow(newVoltage, 2) + 987.46 * newVoltage - 13965;
                } else if (newVoltage < 47.3) {
                    return 10.527 * newVoltage - 466.64;
                } else if (newVoltage < 50.36) {
                    return 1.0895 * Math.pow(newVoltage, 2) - 97.438 * newVoltage + 2203.9;
                } else if (newVoltage < 54) {
                    return -0.5846 * Math.pow(newVoltage, 2) + 72.064 * newVoltage - 2086.4;
                } else {
                    return ONE_HUNDRED;
                }

            case WBY_4820: // 沃博园4820

                if (newVoltage < 38) {
                    return ZERO;
                } else if (newVoltage < 44.84) {
                    return 0.0154 * Math.pow(newVoltage, 3) - 1.789 * Math.pow(newVoltage, 2) + 69.651 * newVoltage - 906.94;
                } else if (newVoltage < 46.35) {
                    return 4.1097 * Math.pow(newVoltage, 2) - 367.3 * newVoltage + 8213.7;
                } else if (newVoltage < 48.14) {
                    return 21.057 * Math.pow(newVoltage, 2) - 1948.1 * newVoltage + 45079;
                } else {
                    return ONE_HUNDRED;
                }

            case XH_4824: // 星恒4824

                if (newVoltage < 39) {
                    return ZERO;
                } else if (newVoltage < 45) {
                    return 0.2334 * Math.pow(newVoltage, 2) - 18.525 * newVoltage + 368.96;
                } else if (newVoltage < 47.1) {
                    return 0.3577 * Math.pow(newVoltage, 2) - 22.62 * newVoltage + 302.01;
                } else if (newVoltage < 50.7) {
                    return 0.8382 * Math.pow(newVoltage, 2) - 72.739 * newVoltage + 1597.7;
                } else if (newVoltage < 54.2) {
                    return -1.5208 * Math.pow(newVoltage, 3) + 239.54 * Math.pow(newVoltage, 2) - 12562 * newVoltage + 219421;
                } else {
                    return ONE_HUNDRED;
                }

            case XP_4820: // 旭派4820

                if (newVoltage < 40.0) {
                    return ZERO;
                } else if (newVoltage < 46.86) {
                    return 0.2025 * Math.pow(newVoltage, 3) - 26.097 * Math.pow(newVoltage, 2) + 1121.1 * newVoltage - 16052;
                } else if (newVoltage < 48.12) {
                    return 22.246 * Math.pow(newVoltage, 2) - 2083.4 * newVoltage + 48795;
                } else if (newVoltage < 48.64) {
                    return 98.959 * Math.pow(newVoltage, 2) - 9507.7 * newVoltage + 228429;
                } else {
                    return ONE_HUNDRED;
                }

            case V48: // 默认48v为13芯，兼容老代码
                return (100.0 * (temp - 3366 * 13)) / (839 * 13);
            case V60: // 默认60v为16芯，兼容老代码
                return (100.0 * (temp - 3366 * 16)) / (839 * 16);
            default: // 默认13芯
                Integer computePercentNum = voltagePlanGateway.computePercent(type, temp);
                if (StringUtils.isNull(computePercentNum)) {
                    computePercentNum = (100 * (temp - 3366 * 13)) / (839 * 13);
                }
                return Double.valueOf(computePercentNum);

        }
    }


}
