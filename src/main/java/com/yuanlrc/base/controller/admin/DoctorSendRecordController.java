package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.dao.admin.DoctorSendRecordDao;
import com.yuanlrc.base.entity.admin.*;
import com.yuanlrc.base.service.admin.*;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 派出医生记录Controller
 */
@RequestMapping("/admin/doctor_send_record")
@Controller
public class DoctorSendRecordController {


    @Autowired
    private SendRecordService sendRecordService;

    @Autowired
    private OldPeopleService oldPeopleService;

    @Autowired
    private UserService userService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private DoctorSendRecordService doctorSendRecordService;


    /**
     * 前往派出医生记录管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, DoctorSendRecord doctorSendRecord, PageBean<DoctorSendRecord> pageBean){
        model.addAttribute("title","派出医生记录列表");
        model.addAttribute("pageBean",doctorSendRecordService.findList(doctorSendRecord,pageBean));
        model.addAttribute("name",doctorSendRecord.getDoctor()==null?"":doctorSendRecord.getDoctor().getName());
        return "admin/doctor_send_record/list";
    }

    /***
     * 派出医生记录添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        List<OldPeople> oldPeopleList = oldPeopleService.findByStatus(OldPeople.AGENT_STATUS);
        model.addAttribute("oldPeopleList",oldPeopleList);
        List<Doctor> doctorList = doctorService.findByStatus(Doctor.ATTENDANCE_STATUS);
        model.addAttribute("doctorList",doctorList);
        return "admin/doctor_send_record/add";
    }

    /***
     * 添加派出医生记录操作
     * @param doctorSendRecord
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(DoctorSendRecord doctorSendRecord){
        CodeMsg validate = ValidateEntityUtil.validate(doctorSendRecord);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(doctorSendRecordService.save(doctorSendRecord)==null){
            return Result.error(CodeMsg.ADMIN_DOCTOR_SEND_RECORD_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑派出医生记录页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("doctorSendRecord",doctorSendRecordService.findById(id));
        List<OldPeople> oldPeopleList = oldPeopleService.findByStatus(OldPeople.AGENT_STATUS);
        model.addAttribute("oldPeopleList",oldPeopleList);
        List<Doctor> doctorList = doctorService.findByStatus(Doctor.ATTENDANCE_STATUS);
        model.addAttribute("doctorList",doctorList);
        return "admin/doctor_send_record/edit";
    }


    /***
     * 编辑派出医生记录操作
     * @param doctorSendRecord
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(DoctorSendRecord doctorSendRecord){
        CodeMsg validate = ValidateEntityUtil.validate(doctorSendRecord);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        DoctorSendRecord byId = doctorSendRecordService.findById(doctorSendRecord.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_DOCTOR_SEND_RECORD_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(doctorSendRecord,byId,"id","createTime","updateTime");
        if(doctorSendRecordService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_DOCTOR_SEND_RECORD_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 派出医生记录删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            doctorSendRecordService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_DOCTOR_SEND_RECORD_DELETE_ERROR);
        }
        return  Result.success(true);
    }


}
