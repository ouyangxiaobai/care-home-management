package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.NoticeType;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Notice;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.NoticeService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 养老院Controller
 */
@RequestMapping("/admin/bead_house")
@Controller
public class BeadHouseController {


    @Autowired
    private BeadHouseService beadHouseService;

    /**
     * 前往养老院管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, BeadHouse beadHouse, PageBean<BeadHouse> pageBean){
        model.addAttribute("title","养老院列表");
        model.addAttribute("pageBean",beadHouseService.findList(beadHouse,pageBean));
        model.addAttribute("currentTitle",beadHouse.getTitle()==null?"":beadHouse.getTitle());
        return "admin/bead_house/list";
    }

    /***
     * 养老院添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        return "admin/bead_house/add";
    }

    /***
     * 添加养老院操作
     * @param beadHouse
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(BeadHouse beadHouse){
        CodeMsg validate = ValidateEntityUtil.validate(beadHouse);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(isExistTitle(beadHouse.getTitle(),beadHouse.getId())){
            return Result.error(CodeMsg.ADMIN_BEADHOUSE_TITLE_ERROR);
        }
        if(beadHouseService.save(beadHouse)==null){
            return Result.error(CodeMsg.ADMIN_BEADHOUSE_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑养老院页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("beadHouse",beadHouseService.findById(id));
        return "admin/bead_house/edit";
    }


    /***
     * 编辑养老院操作
     * @param beadHouse
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(BeadHouse beadHouse){
        CodeMsg validate = ValidateEntityUtil.validate(beadHouse);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(isExistTitle(beadHouse.getTitle(),beadHouse.getId())){
            return Result.error(CodeMsg.ADMIN_BEADHOUSE_TITLE_ERROR);
        }
        BeadHouse byId1 = beadHouseService.findById(beadHouse.getId());
        if(byId1==null){
            return Result.error(CodeMsg.ADMIN_BEADHOUSE_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(beadHouse,byId1,"id","createTime","updateTime");
        if(beadHouseService.save(byId1)==null){
            return Result.error(CodeMsg.ADMIN_BEADHOUSE_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 养老院删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            beadHouseService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_BEADHOUSE_DELETE_ERROR);
        }
        return  Result.success(true);
    }

    /**
     * 检查名称是否存在
     * @param title
     * @param id
     * @return
     */
    public boolean isExistTitle(String title,Long id){
        BeadHouse byTitle = beadHouseService.findByTitle(title);
        if(byTitle!=null){
            if(!byTitle.getId().equals(id)){
                return true;
            }
        }
        return false;

    }
}
