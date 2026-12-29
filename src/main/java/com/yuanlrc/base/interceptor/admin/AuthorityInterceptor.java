package com.yuanlrc.base.interceptor.admin;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.yuanlrc.base.constant.SessionConstant;
import com.yuanlrc.base.entity.admin.Menu;
import com.yuanlrc.base.entity.admin.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.alibaba.fastjson.JSON;
import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.util.MenuUtil;
import com.yuanlrc.base.util.StringUtil;

/**
 * 权限统一管理拦截器
 * @author Administrator
 *
 */
@Component
public class AuthorityInterceptor implements HandlerInterceptor{

	private Logger log = LoggerFactory.getLogger(AuthorityInterceptor.class);
	
	@Override
	public boolean  preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){
		//权限拦截 开始
		//第一步 获取地址栏 接口地址
		String requestURI = request.getRequestURI();
		//第二步 获取 当前登录的用户信息
		Object attribute = request.getSession().getAttribute(SessionConstant.SESSION_USER_LOGIN_KEY);
		User user = (User) attribute;
		//第三步 获取 该角色的所属权限（左侧的菜单及对应的按钮功能）
		List<Menu> authority = user.getRole().getAuthority();
		//第四步 拿当前接口的地址去匹配该角色所属权限
		//isExistUrl 这里的表面意思就是 判断是否存在该url
		if(!MenuUtil.isExistUrl(requestURI,authority)){
			//如果不存在
			//会有两种情况处理
			//第一种 以页面形式处理 就是 重定向页面
			//第二种 以ajax $.get $.post 就是 要返回json字符串

			//属于第二种
				if(StringUtil.isAjax(request)){
					try{
					log.warn("当前接口:"+requestURI+"无权限,已被拦截");
					response.setCharacterEncoding("utf-8");
					//这里不能直接写字符串 这里要通过Jsonbject转换一下 转换成json
					response.getWriter().write(JSON.toJSONString(CodeMsg.ADMIN_NO_RIGHT));
					}catch (Exception e){
						e.printStackTrace();
					}
					return false;
				}
				//属于第一种了
				try {
					log.warn("当前接口:"+requestURI+"无权限,以重定向到登录页面");
					response.sendRedirect("/system/login");
					return false;
				}catch (Exception e){
					e.printStackTrace();
				}
		}
		return true;
	}
}
