package com.xyy.ebike.management.app.impl;


import com.xyy.ebike.management.app.TcpChannelService;
import com.xyy.ebike.management.app.netty.ChannelManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TcpChannelServiceImpl implements TcpChannelService {

    @Autowired
    @Qualifier("mainChannelManager")
    private ChannelManager mainChannelManager;

    @Autowired
    @Qualifier("backupChannelManager")
    private ChannelManager backupChannelManager;


    @Override
    public Boolean deleteMainMap(String devId) {
        mainChannelManager.removeChannel(devId);

        return true;
    }

    @Override
    public Boolean deleteBackupMap(String devId) {
        backupChannelManager.removeChannel(devId);
        return true;
    }
}
