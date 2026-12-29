package com.yuanlrc.base.controller.admin;

import com.alibaba.fastjson.JSONArray;
import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Menu;
import com.yuanlrc.base.entity.admin.Role;
import com.yuanlrc.base.service.admin.MenuService;
import com.yuanlrc.base.service.admin.OperatorLogService;
import com.yuanlrc.base.service.admin.RoleService;
import com.yuanlrc.base.util.MenuUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 角色管理Controller
 */
@RequestMapping("/admin/role")
@Controller
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private MenuService menuService;

    @Autowired
    private OperatorLogService operatorLogService;

    /**
     * 前往角色管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Role role, PageBean<Role> pageBean){
        model.addAttribute("pageBean",roleService.findList(role,pageBean));
        model.addAttribute("title","角色列表");
        model.addAttribute("name",role.getName()==null?"":role.getName());
        return "admin/role/list";
    }


    /**
     * 角色添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        //把所有的菜单全部查询出来
        List<Menu> all = menuService.findAll();
        List<Menu> topMenus = MenuUtil.getTopMenus(all);
        //所有的二级菜单
        List<Menu> secondMenus = MenuUtil.getSecondMenus(all);
        model.addAttribute("topMenus",topMenus); //所有的一级菜单
        model.addAttribute("secondMenus",secondMenus);//所有的二级菜单
        model.addAttribute("thirdMenu",MenuUtil.getThirdMenus(all)); //所有的三级菜单
        return "admin/role/add";
    }

    /**
     *添加角色操作
     * @param role
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(Role role){
        CodeMsg validate = ValidateEntityUtil.validate(role);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        //判断角色名称是否已存在 不用id
        if(roleService.isExistName(role.getName(),0L)){
            return Result.error(CodeMsg.ADMIN_ROLE_NAME_EXIST_ERROR);
        }
        if(roleService.save(role)==null){
            //如果等于null 表示添加失败了
            return Result.error(CodeMsg.ADMIN_ROLE_ADD_ERROR);
        }
        operatorLogService.add("角色添加成功,角色名称:"+role.getName());
        return Result.success(true);
    }

    /**
     * 编辑角色页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name="id")Long id){
        Role byId = roleService.findById(id);
        //把所有的菜单全部查询出来
        List<Menu> all = menuService.findAll();
        List<Menu> topMenus = MenuUtil.getTopMenus(all);
        //所有的二级菜单
        List<Menu> secondMenus = MenuUtil.getSecondMenus(all);
        model.addAttribute("topMenus",topMenus); //所有的一级菜单
        model.addAttribute("secondMenus",secondMenus);//所有的二级菜单
        model.addAttribute("thirdMenu",MenuUtil.getThirdMenus(all)); //所有的三级菜单
        model.addAttribute("role",byId);
        //转换一下List
        List<Menu> authority = byId.getAuthority();
        Object o = JSONArray.toJSON(authority).toString();
        model.addAttribute("authoritys", o);
        return "admin/role/edit";
    }

    /**
     * 角色管理编辑操作
     * @param role
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Role role){
        //验证角色某些字段不能为空
        CodeMsg validate = ValidateEntityUtil.validate(role);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        //验证角色名称是否存在  排除编辑自己本身
        if(roleService.isExistName(role.getName(),role.getId())){
            return Result.error(CodeMsg.ADMIN_ROLE_ADD_ERROR);
        }
        Role byId = roleService.findById(role.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_ROLE_NO_EXIST);
        }
        //保存到数据库 执行update语句
        //在做一步操作
        BeanUtils.copyProperties(role,byId,"id","createTime","updateTime");
        if(roleService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_ROLE_EDIT_ERROR);
        }
        operatorLogService.add("角色编辑成功,角色名称:"+role.getName());
        return Result.success(true);
    }


    /**
     * 根据id删除角色
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> deleteByIds(@RequestParam(name = "id")Long id){
        try{
            roleService.deleteById(id);
            operatorLogService.add("角色删除成功,角色id:"+id);
        }catch (Exception e){
            e.printStackTrace();
            return Result.error(CodeMsg.ADMIN_ROLE_DELETE_ERROR);
        }
        return Result.success(true);
    }
}
