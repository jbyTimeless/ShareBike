package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liu'li'yi
 * @description
 * @date 2021/12/9 16:08
 */
@Data
public class VoiceUpgradeCmd extends Command {

    /**
     * 语音id 列表
     */
    @NotBlank
    private String indexList;

    /**
     * 语音类型
     */
    @NotNull
    private Integer type;

    /**
     * 语音文件CRC16-CCITT校验值
     */
    @NotNull
    private Integer crc;

    /**
     * 语音文件地址
     */
    @NotBlank
    private String url;

    /**
     * 定制语音范围 0: 为定制过设备 1：全量设备 2：指定imei列表
     */
    @NotNull
    private Integer mode;

    /**
     * 设备列表，逗号分割
     */
    private String imeiList;

    /**
     * 服务区列表
     */
    private List<Long> serviceIdList;
}
