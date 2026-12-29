package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Redeem;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.RedeemService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 积分兑换Controller
 */
@RequestMapping("/admin/redeem")
@Controller
public class RedeemController {


    @Autowired
    private RedeemService redeemService;

    /**
     * 前往积分兑换管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Redeem redeem, PageBean<Redeem> pageBean){
        model.addAttribute("title","积分兑换列表");
        model.addAttribute("pageBean",redeemService.findList(redeem,pageBean));
        model.addAttribute("name",redeem.getName()==null?"":redeem.getName());
        return "admin/redeem/list";
    }

    /***
     * 积分兑换添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        return "admin/redeem/add";
    }

    /***
     * 添加积分兑换操作
     * @param redeem
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(Redeem redeem){
        CodeMsg validate = ValidateEntityUtil.validate(redeem);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }

        if(redeemService.save(redeem)==null){
            return Result.error(CodeMsg.ADMIN_REDEEM_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑积分兑换页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("redeem",redeemService.findById(id));
        return "admin/redeem/edit";
    }


    /***
     * 编辑积分兑换操作
     * @param redeem
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Redeem redeem){
        CodeMsg validate = ValidateEntityUtil.validate(redeem);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        Redeem byId1 = redeemService.findById(redeem.getId());
        if(byId1==null){
            return Result.error(CodeMsg.ADMIN_REDEEM_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(redeem,byId1,"id","createTime","updateTime");
        if(redeemService.save(byId1)==null){
            return Result.error(CodeMsg.ADMIN_REDEEM_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 积分兑换删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            redeemService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_REDEEM_DELETE_ERROR);
        }
        return  Result.success(true);
    }

}
