package com.xyy.ebike.management.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Objects;

/**
 * @author liu'jia'qing
 * @description
 * @date 2021/12/13 15:51
 */
@Data
@Accessors(chain = true)
public class GfenceUpgradeConfigEntity extends BaseEntity{

    /**
     * 主键
     */
    private Long id;

    /**
     * 服务区id
     */
    private Long serviceId;

    /**
     * 围栏文件地址
     */
    private String url;

    /**
     * 围栏使能 0:禁止 1:使能 默认:不使能
     */
    private Boolean izFenceEnable;

    /**
     * 上一次使能更新状态 0:禁止 1:使能 默认:不使能
     */
    private Boolean oldIzFenceEnable;

    /**
     * 围栏文件的CRC16-CCITT
     */
    private Integer crc;

    /**
     * 使能定时 0：未定时 1：定时
     */
    private Boolean izTimerEnable;

    private Boolean izCreateRecord;

    /**
     * 围栏文件版本号
     */
    private Long gfenceVersion;

    /**
     * 服务区版本号
     */
    private Long serviceVersion;

    /**
     * 服务区围栏
     */
    private String pointList;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GfenceUpgradeConfigEntity that = (GfenceUpgradeConfigEntity) o;
        return Objects.equals(serviceId,that.serviceId) && Objects.equals(izFenceEnable,that.izFenceEnable)
                && Objects.equals(izTimerEnable,that.izTimerEnable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), serviceId, izFenceEnable, izTimerEnable);
    }

    public Boolean compareFenceVersion(){
        return Objects.equals(gfenceVersion,serviceVersion);
    }

    public Boolean compareFenceEnable(){
        return Objects.equals(izFenceEnable,oldIzFenceEnable);
    }

    public void update(String url, Integer crc){
        this.url = url;
        this.crc = crc;
        this.gfenceVersion = serviceVersion;
        this.oldIzFenceEnable = this.izFenceEnable;
        this.izCreateRecord = true;
    }

    public void add(Long serviceId,String url,Boolean izFenceEnable,Boolean oldIzFenceEnable,Integer crc,Boolean izTimerEnable,Long gfenceVersion){
        this.serviceId = serviceId;
        this.izFenceEnable = izFenceEnable;
        this.oldIzFenceEnable = oldIzFenceEnable;
        this.izTimerEnable = izTimerEnable;
        this.url = url;
        this.crc = crc;
        this.gfenceVersion = gfenceVersion;
        this.izCreateRecord = true;
    }
}
