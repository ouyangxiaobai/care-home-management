package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.*;
import com.yuanlrc.base.service.admin.*;
import com.yuanlrc.base.util.StringUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.hibernate.annotations.Check;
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
 * 入住Controller
 */
@RequestMapping("/admin/check_in")
@Controller
public class CheckInController {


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
     * 前往入住管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, CheckIn checkIn, PageBean<CheckIn> pageBean){
        model.addAttribute("title","入住列表");
        model.addAttribute("pageBean",checkInService.findList(checkIn,pageBean));
        model.addAttribute("name",checkIn.getOldPeople()==null?"":checkIn.getOldPeople().getName());
        return "admin/check_in/list";
    }

    /***
     * 入住添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("oldPeopleList",oldPeopleService.findByStatus(OldPeople.NOT_CHECK_IN_STATUS));
        model.addAttribute("beadHouseList",beadHouseService.findByStatus(BeadHouse.STATUS_NORMAL));
        model.addAttribute("costSchemeList",costSchemeService.findByStatus(CostScheme.USE_STATUS));
        model.addAttribute("nurseWorkList",nurseWorkService.findByStatus(NurseWork.NURSE_WORK_NORMAL));
        return "admin/check_in/add";
    }

    /***
     * 添加入住操作
     * @param checkIn
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(CheckIn checkIn) throws ParseException {
        CodeMsg validate = ValidateEntityUtil.validate(checkIn);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        String[] date = checkIn.getCheckDate().split(" - ");
        String startDate = date[0];
        String endDate = date[1];
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date start = simpleDateFormat.parse(startDate);
        Date end = simpleDateFormat.parse(endDate);
        checkIn.setStartDate(start);
        checkIn.setEndDate(end);
        int days = StringUtil.daysBetween(start, end);
        checkIn.setDays(days);
        CostScheme costScheme = costSchemeService.findById(checkIn.getCostScheme().getId());
        BigDecimal totalMoney = costScheme.getTotalMoney();
        BigDecimal multiply = totalMoney.multiply(BigDecimal.valueOf(days));
        checkIn.setTotalCost(multiply);
        if(!checkInService.save(checkIn)){
            return Result.error(CodeMsg.ADMIN_CHECK_IN_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑入住页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("checkIn",checkInService.findById(id));
        return "admin/check_in/edit";
    }


    /***
     * 编辑入住操作
     * @param checkIn
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(CheckIn checkIn){
        CodeMsg validate = ValidateEntityUtil.validate(checkIn);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        CheckIn byId = checkInService.findById(checkIn.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_CHECK_IN_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(checkIn,byId,"id","createTime","updateTime");
       /* if(checkInService.save(byId)){
            return Result.error(CodeMsg.ADMIN_CHECK_IN_EDIT_ERROR);
        }*/
        return Result.success(true);
    }

    /**
     * 入住删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            checkInService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_CHECK_IN_DELETE_ERROR);
        }
        return  Result.success(true);
    }


    /**
     * 根据养老院id获取楼房
     * @return
     */
    @ResponseBody
    @PostMapping("/get_building")
    public Result<List<Building>> getBuilding(@RequestParam(name = "hid")Long hid){
        List<Building> byBeadHouseId = buildingService.findByBeadHouseId(hid);
        return Result.success(byBeadHouseId);
    }

    /**
     * 根据楼房id获取房间
     * @return
     */
    @ResponseBody
    @PostMapping("/get_room")
    public Result<List<Room>> getRoom(@RequestParam(name = "bid")Long bid){
        List<Room> byBuildingIdAndStatus = roomService.findByBuildingIdAndStatus(bid, Room.STATUS_ON);
        return Result.success(byBuildingIdAndStatus);
    }



}
