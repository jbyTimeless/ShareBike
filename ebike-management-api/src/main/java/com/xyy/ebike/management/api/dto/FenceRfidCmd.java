package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;
import lombok.Data;

@Data
public class FenceRfidCmd extends Command {

    private Long id;

    private  Long fenceId;

    private  String rfidCode;

}
