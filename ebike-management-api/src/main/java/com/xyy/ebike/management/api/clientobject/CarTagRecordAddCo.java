package com.xyy.ebike.management.api.clientobject;

import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * @author liu'jia'qing
 * @description TODO
 * @date 2022/7/14 10:00
 */
@Data
public class CarTagRecordAddCo {

    private Integer code;

    private Integer successCount;

    private Integer errorCount;

    private List<String> errorCarIds;

    private Long billId;

    public CarTagRecordAddCo(){

    }

    public CarTagRecordAddCo(Integer count){
        this.code = 0;
        this.successCount = count;
    }

    public CarTagRecordAddCo(List<String> errorCarIds,Integer count){
        if (CollectionUtils.isEmpty(errorCarIds)){
            this.code = 0;
            this.successCount = count;
        }else {
            this.code = -1;
            this.successCount = count - errorCarIds.size();
            this.errorCount = errorCarIds.size();
            this.errorCarIds = errorCarIds;
        }
    }

}
