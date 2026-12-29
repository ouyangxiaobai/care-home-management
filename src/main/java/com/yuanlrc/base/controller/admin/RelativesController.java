package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.OldPeople;
import com.yuanlrc.base.entity.admin.Relatives;
import com.yuanlrc.base.service.admin.OldPeopleService;
import com.yuanlrc.base.service.admin.RelativesService;
import com.yuanlrc.base.util.StringUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 亲属Controller
 */
@RequestMapping("/admin/relatives/")
@Controller
public class RelativesController {


    @Autowired
    private RelativesService relativesService;

    @Autowired
    private OldPeopleService oldPeopleService;

    /**
     * 前往亲属管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Relatives relatives, PageBean<Relatives> pageBean){
        model.addAttribute("title","亲属列表");
        model.addAttribute("pageBean",relativesService.findList(relatives,pageBean));
        model.addAttribute("name",relatives.getName()==null?"":relatives.getName());
        return "admin/relatives/list";
    }

    /***
     * 亲属添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model,@RequestParam(name = "oid")Long oid){
        model.addAttribute("oldPeople",oldPeopleService.findById(oid));
        return "admin/relatives/add";
    }

    /***
     * 添加亲属操作
     * @param relatives
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(Relatives relatives){
        CodeMsg validate = ValidateEntityUtil.validate(relatives);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(relativesService.save(relatives)==null){
            return Result.error(CodeMsg.ADMIN_RELATIVES_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑亲属页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("relatives",relativesService.findById(id));
        return "admin/relatives/edit";
    }


    /***
     * 编辑亲属操作
     * @param relatives
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Relatives relatives){
        CodeMsg validate = ValidateEntityUtil.validate(relatives);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        Relatives byId = relativesService.findById(relatives.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_RELATIVES_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(relatives,byId,"id","createTime","updateTime","oldPeople");
        if(relativesService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_RELATIVES_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 亲属删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            relativesService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_RELATIVES_DELETE_ERROR);
        }
        return  Result.success(true);
    }

}
