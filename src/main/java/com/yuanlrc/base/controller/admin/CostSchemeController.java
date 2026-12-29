package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.CostScheme;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.CostSchemeService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 费用方案Controller
 */
@RequestMapping("/admin/cost_scheme")
@Controller
public class CostSchemeController {


    @Autowired
    private CostSchemeService costSchemeService;

    /**
     * 前往费用方案管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, CostScheme costScheme, PageBean<CostScheme> pageBean){
        model.addAttribute("title","费用方案列表");
        model.addAttribute("pageBean",costSchemeService.findList(costScheme,pageBean));
        model.addAttribute("name",costScheme.getName()==null?"":costScheme.getName());
        return "admin/cost_scheme/list";
    }

    /***
     * 费用方案添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        return "admin/cost_scheme/add";
    }

    /***
     * 添加费用方案操作
     * @param costScheme
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(CostScheme costScheme){
        CodeMsg validate = ValidateEntityUtil.validate(costScheme);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(isExistName(costScheme.getName(),costScheme.getId())){
            return Result.error(CodeMsg.ADMIN_COST_SCHEME_NAME_EXIST_ERROR);
        }
        if(costSchemeService.save(costScheme)==null){
            return Result.error(CodeMsg.ADMIN_COST_SCHEME_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑费用方案页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("costScheme",costSchemeService.findById(id));
        return "admin/cost_scheme/edit";
    }


    /***
     * 编辑费用方案操作
     * @param costScheme
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(CostScheme costScheme){
        CodeMsg validate = ValidateEntityUtil.validate(costScheme);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(isExistName(costScheme.getName(),costScheme.getId())){
            return Result.error(CodeMsg.ADMIN_COST_SCHEME_NAME_EXIST_ERROR);
        }
        CostScheme byId = costSchemeService.findById(costScheme.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_COST_SCHEME_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(costScheme,byId,"id","createTime","updateTime","selectNumber");
        if(costSchemeService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_COST_SCHEME_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 费用方案删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            costSchemeService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_COST_SCHEME_DELETE_ERROR);
        }
        return  Result.success(true);
    }

    /**
     * 检查名称是否存在
     * @param name
     * @param id
     * @return
     */
    public boolean isExistName(String name,Long id){
        CostScheme byName = costSchemeService.findByName(name);
        if(byName!=null){
            if(!byName.getId().equals(id)){
                return true;
            }
        }
        return false;

    }
}
