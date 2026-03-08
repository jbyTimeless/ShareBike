package com.xyy.ebike.management.api.co;


import lombok.Data;

import java.util.List;

@Data
public class MemOfListCmd {

    private List<String> devIds;

    private String memberOf;
}
