package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Room;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.BuildingService;
import com.yuanlrc.base.service.admin.RoomService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 房间Controller
 */
@RequestMapping("/admin/room")
@Controller
public class RoomController {


    @Autowired
    private RoomService roomService;

    @Autowired
    private BuildingService buildingService;

    /**
     * 前往房间管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Room room, PageBean<Room> pageBean){
        model.addAttribute("title","房间列表");
        model.addAttribute("pageBean",roomService.findList(room,pageBean));
        model.addAttribute("roomNumber",room.getRoomNumber()==null?"":room.getRoomNumber());
        return "admin/room/list";
    }

    /***
     * 房间添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("buildList",buildingService.findAll());
        return "admin/room/add";
    }

    /***
     * 添加房间操作
     * @param room
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(Room room){
        CodeMsg validate = ValidateEntityUtil.validate(room);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(isExistRoomNumber(room.getRoomNumber(),room.getBuilding().getId(),room.getId())){
            return Result.error(CodeMsg.ADMIN_ROOM_ROOM_NUMBER_EXIST_ERROR);
        }
        room.setDefaultNumber(room.getBedNumber());
        if(roomService.save(room)==null){
            return Result.error(CodeMsg.ADMIN_ROOM_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑房间页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("room",roomService.findById(id));
        model.addAttribute("buildList",buildingService.findAll());

        return "admin/room/edit";
    }


    /***
     * 编辑房间操作
     * @param room
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Room room){
        CodeMsg validate = ValidateEntityUtil.validate(room);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(isExistRoomNumber(room.getRoomNumber(),room.getBuilding().getId(),room.getId())){
            return Result.error(CodeMsg.ADMIN_ROOM_ROOM_NUMBER_EXIST_ERROR);
        }
        Room byId = roomService.findById(room.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_ROOM_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(room,byId,"id","createTime","updateTime","defaultNumber");
        if(roomService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_ROOM_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 房间删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            roomService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_ROOM_DELETE_ERROR);
        }
        return  Result.success(true);
    }

    /**
     * 检查房间号是否存在
     * @param roomNumber
     * @param id
     * @return
     */
    public boolean isExistRoomNumber(String roomNumber,Long buildingId,Long id){
        Room room= roomService.findByRoomNumberAndBuildingId(roomNumber,buildingId);
        if(room!=null){
            if(!room.getId().equals(id)){
                return true;
            }
        }
        return false;

    }
}
