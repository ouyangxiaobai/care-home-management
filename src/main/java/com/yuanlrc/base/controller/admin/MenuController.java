package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Menu;
import com.yuanlrc.base.service.admin.MenuService;
import com.yuanlrc.base.service.admin.OperatorLogService;
import com.yuanlrc.base.util.MenuUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 菜单管理Controller
 */
@RequestMapping("/admin/menu")
@Controller
public class MenuController {

    @Autowired
    private MenuService menuService;

    @Autowired
    private OperatorLogService operatorLogService;

    /**
     * 前往菜单管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model){
        List<Menu> findAll = menuService.findAll();
        model.addAttribute("title","菜单列表");
        List<Menu> all = menuService.findAll();
        List<Menu> topMenus = MenuUtil.getTopMenus(all);
        //所有的二级菜单
        List<Menu> secondMenus = MenuUtil.getSecondMenus(all);
        model.addAttribute("topMenus",topMenus); //所有的一级菜单
        model.addAttribute("secondMenus",secondMenus);//所有的二级菜单
        model.addAttribute("thirdMenu",MenuUtil.getThirdMenus(all)); //所有的三级菜单
        model.addAttribute("list",findAll);
        return "admin/menu/list";
    }


    /**
     * 菜单添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        //所有的菜单
        List<Menu> all = menuService.findAll();
        //区分一级菜单和二级菜单
        //一级菜单 区分 规则 parent_id= null 表示一级菜单
        //二级菜单 区分 规则 parent_id=id
        //所有的一级菜单
        List<Menu> topMenus = MenuUtil.getTopMenus(all);
        //所有的二级菜单
        List<Menu> secondMenus = MenuUtil.getSecondMenus(all);
        model.addAttribute("topMenus",topMenus);
        model.addAttribute("secondMenus",secondMenus);
        return "admin/menu/add";
    }

    /**
     *添加菜单操作
     * @param menu
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> menuAdd(Menu menu){
        CodeMsg validate = ValidateEntityUtil.validate(menu);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(menu.getParent()!=null){
            if(menu.getParent().getId()==null){
                //表示上级分类 如果 parent等于null表示一级菜单
                menu.setParent(null);
            }
        }
        if(menuService.save(menu)==null){
            //如果等于null 表示添加失败了
            return Result.error(CodeMsg.ADMIN_MENU_ADD_ERROR);
        }
        operatorLogService.add("菜单添加成功,菜单名称:"+menu.getName());
        return Result.success(true);
    }

    /**
     * 编辑菜单页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String editMenu(Model model, @RequestParam(name="id")Long id){
        Menu menu = menuService.findById(id);
        //所有的菜单
        List<Menu> all = menuService.findAll();
        //区分一级菜单和二级菜单
        //一级菜单 区分 规则 parent_id= null 表示一级菜单
        //二级菜单 区分 规则 parent_id=id
        //所有的一级菜单
        List<Menu> topMenus = MenuUtil.getTopMenus(all);
        //所有的二级菜单
        List<Menu> secondMenus = MenuUtil.getSecondMenus(all);
        model.addAttribute("topMenus",topMenus);
        model.addAttribute("secondMenus",secondMenus);
        model.addAttribute("menu",menu);
        return "admin/menu/edit";
    }

    /**
     * 菜单管理编辑操作
     * @param menu
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Menu menu){
        //验证菜单某些字段不能为空
        CodeMsg validate = ValidateEntityUtil.validate(menu);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        if(menu.getParent()!=null){
            if(menu.getParent().getId()==null){
                //表示上级分类 如果 parent等于null表示一级菜单
                menu.setParent(null);
            }
        }
        //验证菜单id是否存在
        Long id = menu.getId();
        Menu byId = menuService.findById(id);
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_MENU_ID_ERROR);
        }
        //保存到数据库 执行update语句
        //在做一步操作
        BeanUtils.copyProperties(menu,byId,"id","createTime","updateTime");
        if(menuService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_MENU_EDIT_ERROR);
        }
        operatorLogService.add("菜单编辑成功,菜单名称:"+menu.getName());
        return Result.success(true);
    }


    /**
     * 根据ids删除菜单
     * @param ids
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> deleteByIds(@RequestParam(name = "ids")String ids){
        try{
            //第一步 通过,分割字符串
            String[] split = ids.split(",");
            //第二步 创建一个list
            List<Long> idArr = new ArrayList<>();
            //第三步循环这个数组 把id 添加到list里面
            for(String l:split){
                idArr.add(Long.valueOf(l));
            }
            //第四步执行删除操作
            menuService.deleteByIds(idArr);
            operatorLogService.add("菜单删除成功,菜单id:"+ids);
        }catch (Exception e){
            e.printStackTrace();
            return Result.error(CodeMsg.ADMIN_MENU_DELETE_ERROR);
        }
        return Result.success(true);
    }
}
