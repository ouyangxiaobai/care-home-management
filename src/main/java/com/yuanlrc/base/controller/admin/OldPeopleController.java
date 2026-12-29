package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.dao.admin.OldPeopleDao;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.OldPeople;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.OldPeopleService;
import com.yuanlrc.base.util.StringUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 老年人Controller
 */
@RequestMapping("/admin/old_people")
@Controller
public class OldPeopleController {


    @Autowired
    private OldPeopleService oldPeopleService;

    /**
     * 前往老年人管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, OldPeople oldPeople, PageBean<OldPeople> pageBean){
        model.addAttribute("title","老年人列表");
        model.addAttribute("pageBean",oldPeopleService.findList(oldPeople,pageBean));
        model.addAttribute("name",oldPeople.getName()==null?"":oldPeople.getName());
        return "admin/old_people/list";
    }

    /***
     * 老年人添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        return "admin/old_people/add";
    }

    /***
     * 添加老年人操作
     * @param oldPeople
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(OldPeople oldPeople){
        oldPeople.setNo(StringUtil.randomNumber("n"));
        CodeMsg validate = ValidateEntityUtil.validate(oldPeople);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(oldPeopleService.save(oldPeople)==null){
            return Result.error(CodeMsg.ADMIN_OLD_PEOPLE_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑老年人页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("oldPeople",oldPeopleService.findById(id));
        return "admin/old_people/edit";
    }


    /***
     * 编辑老年人操作
     * @param oldPeople
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(OldPeople oldPeople){
        CodeMsg validate = ValidateEntityUtil.validate(oldPeople);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        OldPeople byId = oldPeopleService.findById(oldPeople.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_OLD_PEOPLE_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(oldPeople,byId,"id","createTime","updateTime","no","status");
        if(oldPeopleService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_OLD_PEOPLE_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 老年人删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            oldPeopleService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_OLD_PEOPLE_DELETE_ERROR);
        }
        return  Result.success(true);
    }

}
