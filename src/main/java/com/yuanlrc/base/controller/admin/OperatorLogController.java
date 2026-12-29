package com.yuanlrc.base.controller.admin;

import com.alibaba.fastjson.JSONArray;
import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Menu;
import com.yuanlrc.base.entity.admin.OperatorLog;
import com.yuanlrc.base.entity.admin.Role;
import com.yuanlrc.base.service.admin.MenuService;
import com.yuanlrc.base.service.admin.OperatorLogService;
import com.yuanlrc.base.service.admin.RoleService;
import com.yuanlrc.base.util.MenuUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 日志管理Controller
 */
@RequestMapping("/admin/operator_log")
@Controller
public class OperatorLogController {


    @Autowired
    private OperatorLogService operatorLogService;

    /**
     * 前往日志管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, OperatorLog operatorLog, PageBean<OperatorLog> pageBean){
        model.addAttribute("pageBean",operatorLogService.findList(operatorLog,pageBean));
        model.addAttribute("title","日志列表");
        model.addAttribute("name",operatorLog.getOperatorNamer()==null?"":operatorLog.getOperatorNamer());
        return "admin/operator_log/list";
    }

    /**
     * 根据id删除日志
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> deleteByIds(@RequestParam(name = "id")Long id){
        try{
            operatorLogService.deleteById(id);
        }catch (Exception e){
            e.printStackTrace();
            return Result.error(CodeMsg.ADMIN_OPERATOR_LOG_DELETE_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 删除所有日志操作
     * @return
     */
    @ResponseBody
    @PostMapping("/deleteAll")
    public Result<Boolean>deleteAll(){
        try{
            operatorLogService.deleteAll();
        }catch (Exception e){
            e.printStackTrace();
            return Result.error(CodeMsg.ADMIN_OPERATOR_LOG_DELETE_ERROR);
        }
        return Result.success(true);
    }
}
