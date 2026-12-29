package com.yuanlrc.base.interceptor.admin;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.yuanlrc.base.entity.admin.Menu;
import com.yuanlrc.base.entity.admin.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.alibaba.fastjson.JSON;
import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.config.SiteConfig;
import com.yuanlrc.base.constant.SessionConstant;
import com.yuanlrc.base.util.MenuUtil;
import com.yuanlrc.base.util.StringUtil;

/**
 * 登录拦截器
 * @author Administrator
 *
 */
@Component
public class LoginInterceptor implements HandlerInterceptor{

	private Logger log = LoggerFactory.getLogger(LoginInterceptor.class);
	@Autowired
	private SiteConfig siteConfig;

	//拦截器  拦截请求的
	//拦截url地址的 害怕网站被别人攻击  做第一步防止
	//shiro 权限拦截
	// 主要用于登录 拦截

	@Override
	public boolean  preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){
		//获取地址栏接口地址
		String requestURI = request.getRequestURI();
		//获取session
		HttpSession session = request.getSession();
//		session.setAttribute(SessionConstant.SESSION_USER_AUTH_KEY, AppConfig.ORDER_AUTH);
		//获取session中user的值
		Object attribute = session.getAttribute(SessionConstant.SESSION_USER_LOGIN_KEY);
		if(attribute==null){
			//未登录 或者 登录已失效
			log.warn("用户未登录或会话已失效,重定向到:接口url为:"+requestURI);
			//只有页面是重定向的  ajax都是返回json字符串
			//首先判断是否ajax请求
			//假如你登录系统之后 没有去做任何操作 等一个小时之后 回到电脑旁 去点击按钮事件时
			// 通过ajax请求的话 会造成网络错误或者404
			if(StringUtil.isAjax(request)){
				//如果是
				try{
					//处理一下乱码
					response.setCharacterEncoding("utf-8");
					//servlet框架
					//request  response  doPost doGet  void
					//Json.toJsonString() 因为我们要通过json的形式 返回给ajax
					//将对象转换成json字符串 而并不是简单的字符串
					response.getWriter().write(JSON.toJSONString(CodeMsg.USER_SESSION_EXPIRED));
				}catch (Exception e){
					e.printStackTrace();
				}
				//这里的false意思就是不通过
				return false;
			}
			//页面重定向
			log.warn("登录已失效,准备重定向");
			try{
				response.sendRedirect("/system/login");
			}catch (Exception e){
				e.printStackTrace();
			}
			return false;
		}
		//第二步 放入 全局session值 整个系统页面都可以用的
		//主要放的就是菜单
		if(!StringUtil.isAjax(request)){
			//不是ajax请求
			session.setAttribute("siteName",siteConfig.getSiteName());
			session.setAttribute("siteUrl",siteConfig.getSiteUrl());
			//放全局菜单了
			//这个菜单就是 登录系统之后 左侧导航栏显示的菜单
			List<Menu> authority = new ArrayList<>();
			User user = (User) attribute;
			//获取当前登录用户的角色的权限
			//没有初始化 list
			authority= user.getRole().getAuthority();
			authority= authority.stream().filter(a -> a.isShow() == true).collect(Collectors.toList());
			//放入三个层级 一级 二级 三级菜单
			//放入一级的
			List<Menu> topMenus = MenuUtil.getTopMenus(authority);
			topMenus.sort((menu1,menu2)->menu1.getSort()-menu2.getSort());
			session.setAttribute("userTopMenus",topMenus);
			//放入二级的
			List<Menu> secondMenus = MenuUtil.getSecondMenus(authority);
			secondMenus.sort((menu1,menu2)->menu1.getSort()-menu2.getSort());
			session.setAttribute("userSecondMenus", secondMenus);
			//放入三级的
			//这个三级 是要精准的 三级菜单 而并不是所有的三级菜单
			//这个父级下的所有二级菜单 所有二级菜单下的各个中的三级菜单 一一对应
			//举个例子 点击用户列表 怎么去判断 页面出现的按钮和列表属于用户的？
			//假如用户列表你添加了4个按钮
			//怎么精准的去拿各自的按钮那？
			//通过一个url
			//只拿二级的
			List<Menu> children = MenuUtil.getChildren(MenuUtil.getMenuIdByUrl(requestURI, secondMenus), authority);
			children.sort((menu1,menu2)->menu1.getSort()-menu2.getSort());
			session.setAttribute("userThirdMenus",children);
		}

		return true;
	}
}
