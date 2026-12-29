package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.MailSettings;
import com.yuanlrc.base.entity.admin.OperatorLog;
import com.yuanlrc.base.entity.admin.SafeSettings;
import com.yuanlrc.base.entity.admin.SiteSettings;
import com.yuanlrc.base.service.admin.MailSettingsService;
import com.yuanlrc.base.service.admin.OperatorLogService;
import com.yuanlrc.base.service.admin.SafeSettingsService;
import com.yuanlrc.base.service.admin.SiteSettingsService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 系统设置Controller
 */
@RequestMapping("/admin/site")
@Controller
public class SiteController {

    @Autowired
    private SiteSettingsService siteSettingsService;

    @Autowired
    private SafeSettingsService safeSettingsService;

    @Autowired
    private MailSettingsService mailSettingsService;

    /**
     * 前往系统设置管理页面
     * @return
     */
    @GetMapping("/list")
    public String systemSite(Model model){
        SiteSettings siteSettings = siteSettingsService.findTop1();
        model.addAttribute("siteSettings",siteSettings);
        model.addAttribute("safeSettings",safeSettingsService.findTop1());
        model.addAttribute("mailSettings",mailSettingsService.findTop1());
        model.addAttribute("title","系统设置");
        return "admin/site/system_site";
    }

    /***
     * 添加网站设置操作
     * @param siteSettings
     * @return
     */
    @ResponseBody
    @PostMapping("/site_add")
    public Result<Boolean> saveSiteSettings(SiteSettings siteSettings){
        if(siteSettings.getId()==null){
            //说明是添加 数据库里没有数据
            if(siteSettingsService.save(siteSettings)==null){
            return Result.error(CodeMsg.ADMIN_SET_UP_SITE_ADD_ERROR);
            }
        }else{
            //说明是编辑 数据库里有数据
            SiteSettings byId = siteSettingsService.findById(siteSettings.getId());
            BeanUtils.copyProperties(siteSettings,byId,"id","createTime","updateTime");
            if(siteSettingsService.save(byId)==null){
                return Result.error(CodeMsg.ADMIN_SET_UP_SITE_EDIT_ERROR);
            }
        }
        return Result.success(true);
    }


    /***
     * 添加安全设置操作
     * @param safeSettings
     * @return
     */
    @ResponseBody
    @PostMapping("/safe_add")
    public Result<Boolean> safeAdd(SafeSettings safeSettings){
        if(safeSettings.getId()==null){
            //说明是添加 数据库里没有数据
            if(safeSettingsService.save(safeSettings)==null){
                return Result.error(CodeMsg.ADMIN_SET_UP_SAFE_ADD_ERROR);
            }
        }else{
            //说明是编辑 数据库里有数据
            SafeSettings byId = safeSettingsService.findById(safeSettings.getId());
            BeanUtils.copyProperties(safeSettings,byId,"id","createTime","updateTime");
            if(safeSettingsService.save(byId)==null){
                return Result.error(CodeMsg.ADMIN_SET_UP_SAFE_EDIT_ERROR);
            }
        }
        return Result.success(true);
    }
    /***
     * 添加邮件设置操作
     * @param mailSettings
     * @return
     */
    @ResponseBody
    @PostMapping("/mail_add")
    public Result<Boolean> mailAdd(MailSettings mailSettings){
        if(mailSettings.getId()==null){
            //说明是添加 数据库里没有数据
            if(mailSettingsService.save(mailSettings)==null){
                return Result.error(CodeMsg.ADMIN_SET_UP_MAIL_ADD_ERROR);
            }
        }else{
            //说明是编辑 数据库里有数据
            MailSettings byId = mailSettingsService.findById(mailSettings.getId());
            BeanUtils.copyProperties(mailSettings,byId,"id","createTime","updateTime");
            if(mailSettingsService.save(byId)==null){
                return Result.error(CodeMsg.ADMIN_SET_UP_MAIL_EDIT_ERROR);
            }
        }
        return Result.success(true);
    }



}
