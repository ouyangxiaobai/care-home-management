package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.*;
import com.yuanlrc.base.service.admin.*;
import com.yuanlrc.base.util.StringUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * 来访Controller
 */
@RequestMapping("/admin/visit")
@Controller
public class VisitController {


    @Autowired
    private VisitService visitService;

    @Autowired
    private OldPeopleService oldPeopleService;

    /**
     * 前往来访管理页面
     *
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Visit visit, PageBean<Visit> pageBean) {
        model.addAttribute("title", "来访列表");
        model.addAttribute("pageBean", visitService.findList(visit, pageBean));
        model.addAttribute("name", visit.getName() == null ? "" : visit.getName());
        return "admin/visit/list";
    }

    /***
     * 来访添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("oldPeopleList", oldPeopleService.findAll());
        return "admin/visit/add";
    }

    /***
     * 添加来访操作
     * @param visit
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(Visit visit) throws ParseException {
        CodeMsg validate = ValidateEntityUtil.validate(visit);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        if (visitService.save(visit) == null) {
            return Result.error(CodeMsg.ADMIN_VISIT_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑来访页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id") Long id) {
        model.addAttribute("visit", visitService.findById(id));
        model.addAttribute("oldPeopleList", oldPeopleService.findAll());
        return "admin/visit/edit";
    }


    /***
     * 编辑来访操作
     * @param visit
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Visit visit) {
        CodeMsg validate = ValidateEntityUtil.validate(visit);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        Visit byId = visitService.findById(visit.getId());
        Date visitDate = byId.getVisitDate();
        Date leaveDate = visit.getLeaveDate();
        if (visitDate.getTime() > leaveDate.getTime()) {
            return Result.error(CodeMsg.ADMIN_VISIT_DATE_ERROR);
        }
        if (byId == null) {
            return Result.error(CodeMsg.ADMIN_VISIT_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(visit, byId, "id", "createTime", "updateTime");
        if (visitService.save(byId) == null) {
            return Result.error(CodeMsg.ADMIN_VISIT_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 来访删除操作
     *
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id") Long id) {
        try {
            visitService.deleteById(id);
        } catch (Exception e) {
            return Result.error(CodeMsg.ADMIN_VISIT_DELETE_ERROR);
        }
        return Result.success(true);
    }

}
