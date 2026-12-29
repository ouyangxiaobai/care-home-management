package com.yuanlrc.base.constant;

import java.util.Arrays;
import java.util.List;

/**
 * 系统运行时的常量
 * @author Administrator
 *
 */
public class RuntimeConstant {

	//登录拦截器无需拦截的url
	public static List<String> loginExcludePathPatterns = Arrays.asList(
			"/system/login",
			"/system/welcome",
			"/system/my_profile",
			"/admin/css/**",
			"/system/auth_order",
			"/admin/fonts/**",
			"/admin/js/**",
			"/admin/images/**",
			"/admin/layui/**",
			"/admin/check_in/get_room",
			"/admin/check_in/get_building",
			"/error",
			"/cpacha/generate_cpacha"
		);
	//权限拦截器无需拦截的url
	public static List<String> authorityExcludePathPatterns = Arrays.asList(
			"/system/login",
			"/system/index",
			"/system/welcome",
			"/system/auth_order",
			"/system/my_profile",
			"/system/no_right",
			"/admin/css/**",
			"/admin/fonts/**",
			"/admin/js/**",
			"/admin/images/**",
			"/error",
			"/cpacha/generate_cpacha",
			"/admin/check_in/get_building",
			"/admin/check_in/get_room",
			"/admin/go_out/get_relatives",
			"/system/logout",
			"/system/update_userinfo",
			"/system/update_pwd",
			"/photo/view",
			"/admin/layui/**"
		);
}
