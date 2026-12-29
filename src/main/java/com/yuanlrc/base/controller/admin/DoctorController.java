package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Doctor;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.DoctorService;
import com.yuanlrc.base.util.StringUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 医生Controller
 */
@RequestMapping("/admin/doctor")
@Controller
public class DoctorController {


    @Autowired
    private DoctorService doctorService;

    /**
     * 前往医生管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Doctor doctor, PageBean<Doctor> pageBean){
        model.addAttribute("title","医生列表");
        model.addAttribute("pageBean",doctorService.findList(doctor,pageBean));
        model.addAttribute("name",doctor.getName()==null?"":doctor.getName());
        return "admin/doctor/list";
    }

    /***
     * 医生添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        return "admin/doctor/add";
    }

    /***
     * 添加医生操作
     * @param doctor
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(Doctor doctor){
        CodeMsg validate = ValidateEntityUtil.validate(doctor);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        doctor.setDno(StringUtil.randomNumber("dno"));
        if(doctorService.save(doctor)==null){
            return Result.error(CodeMsg.ADMIN_DOCTOR_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑医生页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("doctor",doctorService.findById(id));
        return "admin/doctor/edit";
    }


    /***
     * 编辑医生操作
     * @param doctor
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Doctor doctor){
        CodeMsg validate = ValidateEntityUtil.validate(doctor);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }

        Doctor byId = doctorService.findById(doctor.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_DOCTOR_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(doctor,byId,"id","createTime","updateTime","dno");
        if(doctorService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_DOCTOR_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 医生删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            doctorService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_DOCTOR_DELETE_ERROR);
        }
        return  Result.success(true);
    }

}
