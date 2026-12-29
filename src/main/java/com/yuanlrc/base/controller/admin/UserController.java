package com.yuanlrc.base.controller.admin;

import com.alibaba.fastjson.JSONArray;
import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Menu;
import com.yuanlrc.base.entity.admin.Role;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.service.admin.MenuService;
import com.yuanlrc.base.service.admin.OperatorLogService;
import com.yuanlrc.base.service.admin.RoleService;
import com.yuanlrc.base.service.admin.UserService;
import com.yuanlrc.base.util.MenuUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理Controller
 */
@RequestMapping("/admin/user")
@Controller
public class UserController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private UserService userService;

    @Autowired
    private OperatorLogService operatorLogService;
    /**
     * 前往用户管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, User user, PageBean<User> pageBean){
        model.addAttribute("pageBean",userService.findList(user,pageBean));
        model.addAttribute("title","用户列表");
        model.addAttribute("name",user.getName()==null?"":user.getName());
        return "admin/user/list";
    }


    /**
     * 用户添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("roleList",roleService.findAll());
        return "admin/user/add";
    }

    /**
     *添加用户操作
     * @param user
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(User user){
        CodeMsg validate = ValidateEntityUtil.validate(user);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(user.getRole()==null){
            return Result.error(CodeMsg.ADMIN_USER_ROLE_EMPTY);
        }
        //判断用户名称是否已存在 不用id
        if(userService.isExistName(user.getName(),0L)){
            return Result.error(CodeMsg.ADMIN_USERNAME_EXIST);
        }
        if(userService.save(user)==null){
            //如果等于null 表示添加失败了
            return Result.error(CodeMsg.ADMIN_USE_ADD_ERROR);
        }
        operatorLogService.add("用户添加成功,用户名称:"+user.getName());
        return Result.success(true);
    }

    /**
     * 编辑用户页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name="id")Long id){
        User byId = userService.findById(id);
        model.addAttribute("user",byId);
        model.addAttribute("roleList",roleService.findAll());
        return "admin/user/edit";
    }

    /**
     * 用户管理编辑操作
     * @param user
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(User user){
        //验证用户某些字段不能为空
        CodeMsg validate = ValidateEntityUtil.validate(user);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        //验证用户名称是否存在  排除编辑自己本身
        if(userService.isExistName(user.getName(),user.getId())){
            return Result.error(CodeMsg.ADMIN_USERNAME_EXIST);
        }
        if(user.getRole()==null){
            return Result.error(CodeMsg.ADMIN_USER_ROLE_EMPTY);
        }

        User byId = userService.findById(user.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_USE_NO_EXIST);
        }
        //保存到数据库 执行update语句
        //在做一步操作
        BeanUtils.copyProperties(user,byId,"id","createTime","updateTime");
        if(userService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_USE_EDIT_ERROR);
        }
        operatorLogService.add("用户编辑成功,用户名称:"+user.getName());
        return Result.success(true);
    }


    /**
     * 根据id删除用户
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> deleteByIds(@RequestParam(name = "id")Long id){
        try{
            userService.deleteById(id);
            operatorLogService.add("用户删除成功,用户id:"+id);
        }catch (Exception e){
            e.printStackTrace();
            return Result.error(CodeMsg.ADMIN_USE_DELETE_ERROR);
        }
        return Result.success(true);
    }
}
