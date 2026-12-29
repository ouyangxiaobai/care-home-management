package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.NurseWork;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.NurseWorkService;
import com.yuanlrc.base.util.StringUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 护工Controller
 */
@RequestMapping("/admin/nurse_work")
@Controller
public class NurseWorkController {


    @Autowired
    private NurseWorkService nurseWorkService;

    /**
     * 前往护工管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, NurseWork nurseWork, PageBean<NurseWork> pageBean){
        model.addAttribute("title","护工列表");
        model.addAttribute("pageBean",nurseWorkService.findList(nurseWork,pageBean));
        model.addAttribute("name",nurseWork.getName()==null?"":nurseWork.getName());
        return "admin/nurse_work/list";
    }

    /***
     * 护工添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        return "admin/nurse_work/add";
    }

    /***
     * 添加护工操作
     * @param nurseWork
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(NurseWork nurseWork){
        CodeMsg validate = ValidateEntityUtil.validate(nurseWork);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        String no = StringUtil.randomNumber("no");
        nurseWork.setNo(no);
        if(nurseWorkService.save(nurseWork)==null){
            return Result.error(CodeMsg.ADMIN_NURSE_WORK_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑护工页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("nurseWork",nurseWorkService.findById(id));
        return "admin/nurse_work/edit";
    }


    /***
     * 编辑护工操作
     * @param nurseWork
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(NurseWork nurseWork){
        CodeMsg validate = ValidateEntityUtil.validate(nurseWork);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }

        NurseWork byId = nurseWorkService.findById(nurseWork.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_NURSE_WORK_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(nurseWork,byId,"id","createTime","updateTime","no");
        if(nurseWorkService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_NURSE_WORK_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 护工删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            nurseWorkService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_NURSE_WORK_DELETE_ERROR);
        }
        return  Result.success(true);
    }

}
