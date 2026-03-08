package com.xyy.ebike.management.api.dto;

import com.xyy.dto.Command;


import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author chenll
 * @version 1.0.0
 * @ClassName SmsRecordSendMsgCmd.java
 * @Description
 * @createTime 2021年11月03日 15:42:00
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MsgSendCmd extends Command {
    /**
     * 消息类型
     */
    @NotNull
    private Integer type;

    /**
     *  消息类型 1系统消息，2短信消息  3APP推送消息
     */
    @NotEmpty
    private Integer[] remindTypes;

    /**
     * 接收人
     */
    @NotEmpty
    private List<ReceivedUser> receivedUser;

}
