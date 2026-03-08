package com.xyy.ebike.management.app;

public interface TcpChannelService {
    Boolean deleteMainMap(String devId);

    Boolean deleteBackupMap(String devId);
}
