package com.xyy.ebike.management.common.manager;

/**
 * 处理并记录日志文件
 *
 * @author wxd
 * @date 2021年11月9日14:12:00
 */
public class LogUtils
{
    public static String getBlock(Object msg)
    {
        if (msg == null)
        {
            msg = "";
        }
        return "[" + msg.toString() + "]";
    }
}
