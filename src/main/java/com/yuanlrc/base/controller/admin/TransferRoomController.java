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
 * 转房记录Controller
 */
@RequestMapping("/admin/transfer_room")
@Controller
public class TransferRoomController {


    @Autowired
    private TransferRoomService transferRoomService;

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
     * 前往转房记录管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, TransferRoom transferRoom, PageBean<TransferRoom> pageBean){
        model.addAttribute("title","转房记录列表");
        model.addAttribute("pageBean",transferRoomService.findList(transferRoom,pageBean));
        model.addAttribute("name",transferRoom.getOldPeople()==null?"":transferRoom.getOldPeople().getName());
        return "admin/transfer_room/list";
    }

    /***
     * 转房记录添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(@RequestParam(name = "cid")Long cid,Model model){
        model.addAttribute("checkIn",checkInService.findById(cid));
        model.addAttribute("oldPeopleList",oldPeopleService.findByStatus(OldPeople.NOT_CHECK_IN_STATUS));
        model.addAttribute("beadHouseList",beadHouseService.findByStatus(BeadHouse.STATUS_NORMAL));
        model.addAttribute("costSchemeList",costSchemeService.findByStatus(CostScheme.USE_STATUS));
        model.addAttribute("nurseWorkList",nurseWorkService.findByStatus(NurseWork.NURSE_WORK_NORMAL));
        return "admin/transfer_room/add";
    }

    /***
     * 添加转房记录操作
     * @param transferRoom
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(TransferRoom transferRoom) throws ParseException {
        CodeMsg validate = ValidateEntityUtil.validate(transferRoom);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        Long id = transferRoom.getCheckIn().getId();
        CheckIn checkIn = checkInService.findById(id);
        if(checkIn.getStatus()!=CheckIn.CHECK_IN_STATUS_ON){
            return Result.error(CodeMsg.ADMIN_TRANSFER_ROOM_STATUS_ERROR);
        }
        transferRoom.setCheckIn(checkIn);
        transferRoom.setOldPeople(checkIn.getOldPeople());
        String[] date = transferRoom.getCheckDate().split(" - ");
        String startDate = date[0];
        String endDate = date[1];
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date start = simpleDateFormat.parse(startDate);
        Date end = simpleDateFormat.parse(endDate);
        transferRoom.setNewStartDate(start);
        transferRoom.setNewEndDate(end);
        int days = StringUtil.daysBetween(start, end);
        transferRoom.setDays(days);
        CostScheme costScheme = costSchemeService.findById(transferRoom.getCostScheme().getId());
        BigDecimal totalMoney = costScheme.getTotalMoney();
        BigDecimal multiply = totalMoney.multiply(BigDecimal.valueOf(days));
        transferRoom.setTotalCost(multiply);
        if(!transferRoomService.save(transferRoom)){
            return Result.error(CodeMsg.ADMIN_TRANSFER_ROOM_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑转房记录页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("checkIn",checkInService.findById(id));
        return "admin/transfer_room/edit";
    }

/*

    */
/***
     * 编辑转房记录操作
     * @param checkIn
     * @return
     *//*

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
       */
/* if(checkInService.save(byId)){
            return Result.error(CodeMsg.ADMIN_CHECK_IN_EDIT_ERROR);
        }*//*

        return Result.success(true);
    }
*/

    /**
     * 转房记录删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            transferRoomService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_TRANSFER_ROOM_DELETE_ERROR);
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


    /**
     * 查看原入住记录
     * @param id
     * @return
     */
    @GetMapping("/view_check_in")
    public String  viewCheckIn(@RequestParam(name = "cid")Long id,Model model){
        CheckIn byId = checkInService.findById(id);
        model.addAttribute("checkIn",byId);
        return "admin/transfer_room/view_check_in";
    }

}
