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
 * 外出Controller
 */
@RequestMapping("/admin/go_out")
@Controller
public class GoOutController {


    @Autowired
    private CheckInService checkInService;

    @Autowired
    private OldPeopleService oldPeopleService;

    @Autowired
    private GoOutService goOutService;

    @Autowired
    private RelativesService relativesService;

    /**
     * 前往外出管理页面
     *
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, GoOut goOut, PageBean<GoOut> pageBean) {
        model.addAttribute("title", "外出列表");
        model.addAttribute("pageBean", goOutService.findList(goOut, pageBean));
        model.addAttribute("name", goOut.getOldPeople() == null ? "" : goOut.getOldPeople().getName());
        return "admin/go_out/list";
    }

    /***
     * 外出添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("oldPeopleList",oldPeopleService.findAll());
        return "admin/go_out/add";
    }

    /***
     * 添加外出操作
     * @param goOut
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(GoOut goOut) {
        CodeMsg validate = ValidateEntityUtil.validate(goOut);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        Date startDate = goOut.getStartDate();
        Date endDate = goOut.getEndDate();
        if(startDate.getTime()>endDate.getTime()){
            return Result.error(CodeMsg.ADMIN_GO_OUT_DATE_ERROR);
        }
        if(!goOutService.save(goOut)){
            return Result.error(CodeMsg.ADMIN_GO_OUT_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑外出页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id") Long id) {
        GoOut byId = goOutService.findById(id);
        model.addAttribute("goOut", byId);
        model.addAttribute("oldPeopleList",oldPeopleService.findAll());
        model.addAttribute("relativeList",relativesService.findByOldPeopleId(byId.getOldPeople().getId()));
        return "admin/go_out/edit";
    }


    /***
     * 编辑外出操作
     * @param goOut
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(GoOut goOut) {
        CodeMsg validate = ValidateEntityUtil.validate(goOut);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        GoOut byId = goOutService.findById(goOut.getId());
        if (byId == null) {
            return Result.error(CodeMsg.ADMIN_GO_OUT_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(goOut, byId, "id", "createTime", "updateTime","oldPeople");
        if (!goOutService.save(byId)) {
            return Result.error(CodeMsg.ADMIN_TRANSFER_ROOM_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 外出删除操作
     *
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id") Long id) {
        try {
            goOutService.deleteById(id);
        } catch (Exception e) {
            return Result.error(CodeMsg.ADMIN_GO_OUT_DELETE_ERROR);
        }
        return Result.success(true);
    }


    /**
     * 获取老人亲属
     * @param oid
     * @return
     */
    @ResponseBody
    @PostMapping("/get_relatives")
    public Result<List<Relatives>> getRelatives(@RequestParam(name = "oid")Long oid){
        List<Relatives> byOldPeopleId = relativesService.findByOldPeopleId(oid);
        return Result.success(byOldPeopleId);
    }

}
