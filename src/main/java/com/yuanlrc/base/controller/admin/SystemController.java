package com.yuanlrc.base.controller.admin;


import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.Result;

import com.yuanlrc.base.constant.SessionConstant;
import com.yuanlrc.base.entity.admin.OrderAuth;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.listener.SessionListener;
import com.yuanlrc.base.service.admin.*;
import com.yuanlrc.base.util.IpUtil;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 系统controller
 */
@RequestMapping("/system")
@Controller
public class SystemController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private NoticeService noticeService;

    @Value(value ="${server.port}")
    private int port;

    @Autowired
    private OrderAuthService orderAuthService;
    @Value("${show.tips.text}")
    private String showTipsText;
    @Value("${show.tips.url.text}")
    private String showTipsUrlText;
    @Value("${show.tips.btn.text}")
    private String showTipsBtnText;
    @Value("${show.tips.url}")
    private String showTipsUtl;

    @Autowired
    private OperatorLogService operatorLogService;



    /**
     * 后台首页
     * @return
     */
    @GetMapping("/index")
    public String index(){
        return "/admin/system/index";
    }

    /**
     * 欢迎页
     * @return
     */
    @GetMapping("/welcome")
    public String welcome(Model model) throws UnknownHostException {
        model.addAttribute("roleCount",roleService.total());
        model.addAttribute("userCount",userService.total());
        model.addAttribute("noticeCount",noticeService.total());
        model.addAttribute("logCount",operatorLogService.total());
        model.addAttribute("sessionUserCount", SessionListener.onlineUserCount);
        model.addAttribute("noticeList",noticeService.findAll());
        model.addAttribute("currentIp", IpUtil.getIp());
        model.addAttribute("systemName",IpUtil.systemName());
        model.addAttribute("systemVesionName",IpUtil.systemVesionName());
        model.addAttribute("pcName",IpUtil.pcName());
        model.addAttribute("workspaceName",IpUtil.workSpaceName());
        model.addAttribute("jdkVersion",IpUtil.jdkVesion());
        model.addAttribute("port",port);
        model.addAttribute("showTipsText", showTipsText);
        model.addAttribute("showTipsUrlText", showTipsUrlText);
        model.addAttribute("showTipsUtl", showTipsUtl);
        model.addAttribute("showTipsBtnText", showTipsBtnText);
        return "/admin/system/welcome";
    }


    /**
     * 登录页面
     * @return
     */
    @GetMapping("/login")
    public String login(){
        return "/admin/system/login";
    }


    /**
     * 后台登陆操作
     * @param user
     * @return
     */
    @ResponseBody
    @PostMapping("/login")
    public Result<Boolean> login(User user, @RequestParam(name = "cpacha")String cpacha){
         //第一步 验证 用户名、密码、验证码是否为空
        String name = user.getName();
        String password = user.getPassword();
        if(StringUtils.isEmpty(name)){
            return Result.error(CodeMsg.ADMIN_USERNAME_NO_EXIST);
        }
        if(StringUtils.isEmpty(password)){
            return Result.error(CodeMsg.ADMIN_LOGIN_PASSWORD_NOT_EXIST_ERROR);
        }
        if(StringUtils.isEmpty(cpacha)){
            return Result.error(CodeMsg.ADMIN_LOGIN_CPACHA_NOT_EXIST_ERROR);
        }
        //验证验证码是否正确
        String adminLogin = (String) SessionUtil.get("admin_login");
        //验证码 验证的时候要忽略大小写
        if(!adminLogin.equalsIgnoreCase(cpacha)){
            return Result.error(CodeMsg.ADMIN_LOGIN_CPACHA_ERROR);
        }
        //第二步 根据 用户名查询用户
        User byName = userService.findByName(name);
        if(byName==null){
            //从数据库中 查user表 根据用户名 没有查询到
            return Result.error(CodeMsg.ADMIN_LOGIN_USER_NOT_EXIST_ERROR);
        }
        //如果从数据库查询出来
        //匹配密码 数据库密码和你登录页面填写的密码是否一样 如果不一样 提示密码错误
        if(!byName.getPassword().equals(password)){
            return Result.error(CodeMsg.ADMIN_PASSWORD_ERROR);
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        operatorLogService.add("用户名称:"+byName.getName()+"时间:"+simpleDateFormat.format(new Date())+"时登录系统");
        //密码正确
        SessionUtil.set(SessionConstant.SESSION_USER_LOGIN_KEY,byName);
        return Result.success(true);
    }
    @RequestMapping(value="/auth_order",method=RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> authOrder(@RequestParam(name="orderSn",required=true)String orderSn,@RequestParam(name="phone",required=true)String phone){
        if(orderSn.length() < 18){
            return Result.error(CodeMsg.ORDER_SN_ERROR);
        }
        if(phone.length() < 11){
            return Result.error(CodeMsg.PHONE_ERROR);
        }
        if(!StringUtil.authOrder(orderSn, phone)){
            return Result.error(CodeMsg.ORDER_AUTH_ERROR);
        }
        OrderAuth orderAuth = new OrderAuth();
        orderAuth.setMac(StringUtil.getMac());
        orderAuth.setOrderSn(orderSn);
        orderAuth.setPhone(phone);
        orderAuthService.save(orderAuth);
//        AppConfig.ORDER_AUTH = 1;
        return Result.success(true);
    }
    /**
     * 后台用户注销操作
     * @return
     */
    @GetMapping("/logout")
    public String logout(HttpSession session){
        User loginedUser = SessionUtil.getLoginedUser();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        operatorLogService.add("用户名称:"+loginedUser.getName()+"时间:"+simpleDateFormat.format(new Date())+"时注销登录");
        SessionUtil.set( SessionConstant.SESSION_USER_LOGIN_KEY,null);
        return "/admin/system/login";
    }


    /**
     * 个人信息页面
     * @param model
     * @return
     */
    @GetMapping("/my_profile")
    public String myProfile(Model model){
        User loginedUser = SessionUtil.getLoginedUser();
        model.addAttribute("user",loginedUser);
        return "/admin/system/my_profile";
    }

    /**
     * 个人信息更新操作
     * @param user
     * @return
     */
    @ResponseBody
    @PostMapping("/my_profile")
    public Result<Boolean> myProfile(User user){
        Long id = user.getId();
        User user1 = userService.findById(id);
        user1.setHeadPic(user.getHeadPic());
        user1.setMobile(user.getMobile());
        user1.setEmail(user.getEmail());
        user1.setSex(user.getSex());
        if(userService.save(user1)==null){
            return Result.error(CodeMsg.ADMIN_SYSTEM_PROFILE_UPDATE_ERROR);
        }
        SessionUtil.set(SessionConstant.SESSION_USER_LOGIN_KEY,user1);
        return Result.success(true);
    }


    /**
     * 更新密码
     * @param oldPassword
     * @param newPassword
     * @return
     */
    @ResponseBody
    @PostMapping("/update_password")
    public Result<Boolean> updatePassword(@RequestParam(name = "oldPassword")String oldPassword,@RequestParam(name = "newPassword")String newPassword){
        if(StringUtils.isEmpty(oldPassword)){
            return Result.error(CodeMsg.USER_OLD_PASSWORD_NOT_EMPTY_ERROR);
        }
        if(StringUtils.isEmpty(oldPassword)){
            return Result.error(CodeMsg.USER_NEW_PASSWORD_NOT_EMPTY_ERROR);
        }
        User loginedUser = SessionUtil.getLoginedUser();
        User user = userService.findById(loginedUser.getId());
        String password = user.getPassword();
        if(!password.equals(oldPassword)){
            return Result.error(CodeMsg.ADMIN_USER_UPDATE_PWD_ERROR);
        }
        user.setPassword(newPassword);
        if(userService.save(user)==null){
            return Result.error(CodeMsg.USER_UPDATE_PASSWORD_ERROR);
        }
        SessionUtil.set(SessionConstant.SESSION_USER_LOGIN_KEY,user);
        return Result.success(true);
    }
}
