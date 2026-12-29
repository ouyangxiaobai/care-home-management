package com.yuanlrc.base.util;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Properties;

/**
 * 关于ip的工具类
 */
public class IpUtil {

    /**
     * 获取ip地址
     * @return
     * @throws UnknownHostException
     */
    public static String getIp() throws UnknownHostException {
        InetAddress localHost = InetAddress.getLocalHost();
        byte[] address = localHost.getAddress();
        String hostAddress = localHost.getHostAddress();
        return hostAddress;
    }

    /**
     * 获取电脑名称
     * @return
     * @throws UnknownHostException
     */
    public static String pcName() throws UnknownHostException {
        InetAddress addr = InetAddress.getLocalHost();
        String hostName=addr.getHostName().toString(); //获取本机计算机名称
       return hostName;
    }

    /**
     * 获取系统名称
     * @return
     * @throws UnknownHostException
     */
    public static String systemName() throws UnknownHostException {
        Properties props=System.getProperties();
       return props.getProperty("os.name");
    }
    /**
     * 获取系统版本
     * @return
     * @throws UnknownHostException
     */
    public static String systemVesionName() throws UnknownHostException {
        Properties props=System.getProperties();
        return props.getProperty("os.version");
    }

    /**
     * 获取当前项目的工作路径
     * @return
     */
    public static String workSpaceName(){
        Properties props=System.getProperties();
        return props.getProperty("user.dir");
    }

    /**
     * 获取当前java版本
     * @return
     */
    public static String jdkVesion(){
        Properties props=System.getProperties();
       return  props.getProperty("java.version");
    }
}
