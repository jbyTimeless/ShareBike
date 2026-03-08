package com.xyy.ebike.management.api.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Attribute{

    //sign_id
    private String signalId;
    private BigDecimal n_value;
    private String s_value;

    private String doorId;


    public Attribute(String signalId, BigDecimal n_value) {
        this.signalId = signalId;
        this.n_value = n_value;
    }

    public Attribute(String signalId, BigDecimal n_value,String doorId) {
        this.signalId = signalId;
        this.n_value = n_value;
        this.doorId = doorId;
    }
}