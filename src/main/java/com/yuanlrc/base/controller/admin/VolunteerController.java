package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Role;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.service.admin.OperatorLogService;
import com.yuanlrc.base.service.admin.RoleService;
import com.yuanlrc.base.service.admin.UserService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 志愿者管理Controller
 */
@RequestMapping("/admin/volunteer/")
@Controller
public class VolunteerController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private UserService userService;

    @Autowired
    private OperatorLogService operatorLogService;

    /**
     * 前往志愿者管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, User user, PageBean<User> pageBean){
        User loginedUser = SessionUtil.getLoginedUser();
        Role role = loginedUser.getRole();
        user.setRole(role);
        model.addAttribute("pageBean",userService.findVolunteerList(user,pageBean));
        model.addAttribute("title","志愿者列表");
        model.addAttribute("name",user.getName()==null?"":user.getName());
        return "admin/volunteer/list";
    }


    /**
     * 志愿者添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        return "admin/volunteer/add";
    }

    /**
     *添加志愿者操作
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
        Role role = roleService.findById(3L);
        user.setRole(role);
        //判断志愿者名称是否已存在 不用id
        if(userService.isExistName(user.getName(),0L)){
            return Result.error(CodeMsg.ADMIN_USERNAME_EXIST);
        }
        if(userService.save(user)==null){
            //如果等于null 表示添加失败了
            return Result.error(CodeMsg.ADMIN_USE_ADD_ERROR);
        }
        operatorLogService.add("志愿者添加成功,志愿者名称:"+user.getName());
        return Result.success(true);
    }


    /**
     * 编辑志愿者页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name="id")Long id){
        User byId = userService.findById(id);
        model.addAttribute("volunteer",byId);
        return "admin/volunteer/edit";
    }

    /**
     * 志愿者管理编辑操作
     * @param user
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(User user){
        //验证志愿者某些字段不能为空
        CodeMsg validate = ValidateEntityUtil.validate(user);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        //验证志愿者名称是否存在  排除编辑自己本身
        if(userService.isExistName(user.getName(),user.getId())){
            return Result.error(CodeMsg.ADMIN_USERNAME_EXIST);
        }
        User byId = userService.findById(user.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_USE_NO_EXIST);
        }
        //保存到数据库 执行update语句
        //在做一步操作
        BeanUtils.copyProperties(user,byId,"id","createTime","updateTime","role");
        if(userService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_USE_EDIT_ERROR);
        }
        operatorLogService.add("志愿者编辑成功,志愿者名称:"+user.getName());
        return Result.success(true);
    }


    /**
     * 根据id删除志愿者
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> deleteByIds(@RequestParam(name = "id")Long id){
        try{
            userService.deleteById(id);
            operatorLogService.add("志愿者删除成功,志愿者id:"+id);
        }catch (Exception e){
            e.printStackTrace();
            return Result.error(CodeMsg.ADMIN_USE_DELETE_ERROR);
        }
        return Result.success(true);
    }

}
