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
 * 退住Controller
 */
@RequestMapping("/admin/check_out")
@Controller
public class CheckOutController {

    @Autowired
    private CheckOutService checkOutService;

    @Autowired
    private CheckInService checkInService;

    @Autowired
    private OldPeopleService oldPeopleService;

    @Autowired
    private BuildingService buildingService;

    @Autowired
    private RoomService roomService;

    @Autowired
    private BeadHouseService beadHouseService;

    @Autowired
    private CostSchemeService costSchemeService;

    @Autowired
    private NurseWorkService nurseWorkService;

    /**
     * 前往退住管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, CheckOut checkOut, PageBean<CheckOut> pageBean){
        model.addAttribute("title","退住列表");
        model.addAttribute("pageBean",checkOutService.findList(checkOut,pageBean));
        model.addAttribute("name",checkOut.getOldPeople()==null?"":checkOut.getOldPeople().getName());
        return "admin/check_out/list";
    }

    /***
     * 退住添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        return "admin/check_out/add";
    }

    /**
     * 退房
     * @param id
     * @return
     */
    @PostMapping("/add")
    @ResponseBody
    public Result<Boolean> checkOut(@RequestParam(name = "id")Long id){
        CheckIn checkIn = checkInService.findById(id);
        if(checkIn.getStatus()==CheckIn.CHECK_IN_OUT_STATUS){
         return Result.error(CodeMsg.ADMIN_CHECK_OUT_STATUS_ERROR);
        }
        CheckOut checkOut = new CheckOut();
        checkOut.setCheckIn(checkIn);
        checkOut.setOldPeople(checkIn.getOldPeople());
        if(!checkOutService.save(checkOut)){
            return Result.error(CodeMsg.ADMIN_CHECK_OUT_ADD_ERROR);
        }
        return Result.success(true);
    }


    /**
     * 退住记录删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            checkOutService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_CHECK_OUT_DELETE_ERROR);
        }
        return  Result.success(true);
    }
}
