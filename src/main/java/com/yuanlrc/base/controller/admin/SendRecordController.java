package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.OldPeople;
import com.yuanlrc.base.entity.admin.SendRecord;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.OldPeopleService;
import com.yuanlrc.base.service.admin.SendRecordService;
import com.yuanlrc.base.service.admin.UserService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 派出志愿者记录Controller
 */
@RequestMapping("/admin/send_record")
@Controller
public class SendRecordController {


    @Autowired
    private SendRecordService sendRecordService;

    @Autowired
    private OldPeopleService oldPeopleService;

    @Autowired
    private UserService userService;


    /**
     * 前往派出志愿者记录管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, SendRecord sendRecord, PageBean<SendRecord> pageBean){
        User loginedUser = SessionUtil.getLoginedUser();
        sendRecord.setUser(loginedUser);
        model.addAttribute("title","派出志愿者记录列表");
        model.addAttribute("pageBean",sendRecordService.findList(sendRecord,pageBean));
        model.addAttribute("name",sendRecord.getUser()==null?"":sendRecord.getUser().getName());
        return "admin/send_record/list";
    }

    /***
     * 派出志愿者记录添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        List<OldPeople> oldPeopleList = oldPeopleService.findByStatus(OldPeople.AGENT_STATUS);
        model.addAttribute("oldPeopleList",oldPeopleList);
        List<User> volunteerList = userService.findByRoleId(3L);
        model.addAttribute("volunteerList",volunteerList);
        return "admin/send_record/add";
    }

    /***
     * 添加派出志愿者记录操作
     * @param sendRecord
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(SendRecord sendRecord){
        CodeMsg validate = ValidateEntityUtil.validate(sendRecord);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(sendRecordService.save(sendRecord)==null){
            return Result.error(CodeMsg.ADMIN_SEND_RECORD_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑派出志愿者记录页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("sendRecord",sendRecordService.findById(id));
        List<User> volunteerList = userService.findByRoleId(3L);
        model.addAttribute("volunteerList",volunteerList);
        List<OldPeople> oldPeopleList = oldPeopleService.findByStatus(OldPeople.AGENT_STATUS);
        model.addAttribute("oldPeopleList",oldPeopleList);
        return "admin/send_record/edit";
    }


    /***
     * 编辑派出志愿者记录操作
     * @param sendRecord
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(SendRecord sendRecord){
        CodeMsg validate = ValidateEntityUtil.validate(sendRecord);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }

        SendRecord byId1 = sendRecordService.findById(sendRecord.getId());
        if(byId1==null){
            return Result.error(CodeMsg.ADMIN_SEND_RECORD_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(sendRecord,byId1,"id","createTime","updateTime","status","completeDate");
        if(sendRecordService.save(byId1)==null){
            return Result.error(CodeMsg.ADMIN_SEND_RECORD_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 派出志愿者记录删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            sendRecordService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_SEND_RECORD_DELETE_ERROR);
        }
        return  Result.success(true);
    }


    /**
     * 完成任务操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/complete")
    public Result<Boolean>  complete(@RequestParam(name = "id")Long id){
        SendRecord sendRecord = sendRecordService.findById(id);
        if(sendRecord==null){
            return Result.error(CodeMsg.ADMIN_SEND_RECORD_NOT_EXIST_ERROR);
        }
        boolean b = sendRecordService.completeStatus(sendRecord);
        if(!b){
            return Result.error(CodeMsg.ADMIN_SEND_RECORD_COMPLETE_ERROR);
        }
        return Result.success(true);
    }

}
