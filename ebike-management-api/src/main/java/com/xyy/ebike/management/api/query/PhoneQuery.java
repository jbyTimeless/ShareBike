package com.xyy.ebike.management.api.query;

import com.xyy.dto.Query;
import lombok.Data;

/**
 * @Description TODO
 * @Author HU WEI
 * Date 2022/8/17 17:21
 */
@Data
public class PhoneQuery extends Query {

    private String phone;

    private String password;

}
