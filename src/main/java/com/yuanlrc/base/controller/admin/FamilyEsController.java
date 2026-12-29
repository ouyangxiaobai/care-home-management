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

/**
 * 家庭代管Controller
 */
@RequestMapping("/admin/family_es")
@Controller
public class FamilyEsController {


    @Autowired
    private FamilyEsService familyEsService;

    @Autowired
    private OldPeopleService oldPeopleService;

    @Autowired
    private CostSchemeService costSchemeService;


    /**
     * 前往家庭代管管理页面
     *
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, FamilyEs familyEs, PageBean<FamilyEs> pageBean) {
        model.addAttribute("title", "家庭代管列表");
        model.addAttribute("pageBean", familyEsService.findList(familyEs, pageBean));
        model.addAttribute("name", familyEs.getOldPeople() == null ? "" : familyEs.getOldPeople().getName());
        return "admin/family_es/list";
    }

    /***
     * 家庭代管添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("oldPeopleList", oldPeopleService.findByStatus(OldPeople.AGENT_STATUS));
        model.addAttribute("costSchemeList", costSchemeService.findAll());
        return "admin/family_es/add";
    }

    /***
     * 添加家庭代管操作
     * @param familyEs
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(FamilyEs familyEs) throws ParseException {
        CodeMsg validate = ValidateEntityUtil.validate(familyEs);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        String[] date = familyEs.getCheckDate().split(" - ");
        String startDate = date[0];
        String endDate = date[1];
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date start = simpleDateFormat.parse(startDate);
        Date end = simpleDateFormat.parse(endDate);
        familyEs.setStartDate(start);
        familyEs.setEndDate(end);
        int days = StringUtil.daysBetween(start, end);
        familyEs.setDays(days);
        CostScheme costScheme = costSchemeService.findById(familyEs.getCostScheme().getId());
        BigDecimal totalMoney = costScheme.getTotalMoney();
        BigDecimal multiply = totalMoney.multiply(BigDecimal.valueOf(days));
        familyEs.setTotalCost(multiply);
        if (!familyEsService.save(familyEs)) {
            return Result.error(CodeMsg.ADMIN_FAMILY_ES_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑家庭代管页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id") Long id) {
        model.addAttribute("familyEs", familyEsService.findById(id));
        model.addAttribute("costSchemeList", costSchemeService.findAll());

        return "admin/family_es/edit";
    }


    /***
     * 编辑家庭代管操作
     * @param familyEs
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(FamilyEs familyEs) throws ParseException {
        Long id = familyEs.getId();
        FamilyEs familyEs1 = familyEsService.findById(id);
        CostScheme costScheme = costSchemeService.findById(familyEs.getCostScheme().getId());
        BigDecimal totalMoney = familyEs1.getCostScheme().getTotalMoney();
        Date startDate = familyEs1.getStartDate();
        Date currentDate = new Date();
        familyEs1.setCostScheme(costScheme);
        BigDecimal totalMoney1 = costScheme.getTotalMoney();
        if(startDate.getTime()>currentDate.getTime()){
            familyEs1.setStartDate(currentDate);
            int days = familyEs1.getDays();
            BigDecimal curDay = BigDecimal.valueOf(days);
            BigDecimal multiply = totalMoney1.multiply(curDay);
            familyEs1.setTotalCost(multiply);
        }else{
            int days = StringUtil.daysBetween(startDate, currentDate);
            BigDecimal day = BigDecimal.valueOf(days);
            BigDecimal currentMoney = totalMoney.multiply(day);
            int currentDay = familyEs1.getDays() - days;
            familyEs1.setDays(currentDay);
            BigDecimal multiply = BigDecimal.valueOf(currentDay).multiply(totalMoney1);
            familyEs1.setTotalCost(multiply.add(currentMoney));
        }
        if (!familyEsService.save(familyEs1)) {
            return Result.error(CodeMsg.ADMIN_FAMILY_ES_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 家庭代管删除操作
     *
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id") Long id) {
        try {
            familyEsService.deleteById(id);
        } catch (Exception e) {
            return Result.error(CodeMsg.ADMIN_BUILDING_DELETE_ERROR);
        }
        return Result.success(true);
    }


}
