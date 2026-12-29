package com.yuanlrc.base.constant;
/**
 * 关于session的所有常量统一存放类
 * @author Administrator
 *
 */
public class SessionConstant {

	//存 不经常变化的  就是 可能永远不会变的 常量
	//统一一个 后台登录 的一个session 在后台会获取用户信息 在这里就统一写好 不变  如果你要取的话就在这里看一下key 因为key是不经常变化的
	//统一规范 不然私自改动
	public static final String SESSION_USER_LOGIN_KEY = "ylrc_user";

	public static final String SESSION_USER_AUTH_KEY = "ylrc_auth";

}
