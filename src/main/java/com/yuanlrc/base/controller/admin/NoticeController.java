package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.NoticeType;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.MailSettings;
import com.yuanlrc.base.entity.admin.Notice;
import com.yuanlrc.base.entity.admin.SafeSettings;
import com.yuanlrc.base.entity.admin.SiteSettings;
import com.yuanlrc.base.service.admin.MailSettingsService;
import com.yuanlrc.base.service.admin.NoticeService;
import com.yuanlrc.base.service.admin.SafeSettingsService;
import com.yuanlrc.base.service.admin.SiteSettingsService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 公告Controller
 */
@RequestMapping("/admin/notice")
@Controller
public class NoticeController {


    @Autowired
    private NoticeService noticeService;

    /**
     * 前往公告管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Notice notice, PageBean<Notice> pageBean){
        model.addAttribute("title","公告列表");
        model.addAttribute("pageBean",noticeService.findList(notice,pageBean));
        model.addAttribute("currentTitle",notice.getTitle()==null?"":notice.getTitle());
        model.addAttribute("noticeType",NoticeType.values());
        return "admin/notice/list";
    }

    /***
     * 公告添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("noticeType", NoticeType.values());
        return "admin/notice/add";
    }

    /***
     * 添加公告操作
     * @param notice
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(Notice notice){
        CodeMsg validate = ValidateEntityUtil.validate(notice);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(noticeService.save(notice)==null){
            return Result.error(CodeMsg.ADMIN_NOTICE_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑公告页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("notice",noticeService.findById(id));
        model.addAttribute("noticeType",NoticeType.values());
        return "admin/notice/edit";
    }


    /***
     * 编辑公告操作
     * @param notice
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Notice notice){
        CodeMsg validate = ValidateEntityUtil.validate(notice);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        Notice byId = noticeService.findById(notice.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_NOTICE_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(notice,byId,"id","createTime","updateTime");
        if(noticeService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_NOTICE_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 公告删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            noticeService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_NOTICE_DELETE_ERROR);
        }
        return  Result.success(true);
    }


}
