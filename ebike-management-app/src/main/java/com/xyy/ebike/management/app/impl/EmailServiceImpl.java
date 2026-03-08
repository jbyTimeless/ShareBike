package com.xyy.ebike.management.app.impl;

import com.xyy.ebike.management.api.dto.EmailSendCmd;
import com.xyy.ebike.management.app.EmailService;
import com.xyy.profile.annotation.JProfiler;
import org.springframework.stereotype.Service;

/**
 * @author wxd
 * @date 2021-11-29 11:42
 */
@Service
public class EmailServiceImpl implements EmailService {
    @JProfiler
    @Override
    public Boolean send(EmailSendCmd cmd) {
        return true;
    }
}
