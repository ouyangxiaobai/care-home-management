package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Building;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.BuildingService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 楼栋Controller
 */
@RequestMapping("/admin/building")
@Controller
public class BuildingController {


    @Autowired
    private BuildingService buildingService;

    @Autowired
    private BeadHouseService beadHouseService;

    /**
     * 前往楼栋管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Building building, PageBean<Building> pageBean){
        model.addAttribute("title","楼栋列表");
        model.addAttribute("pageBean",buildingService.findList(building,pageBean));
        model.addAttribute("name",building.getName()==null?"":building.getName());
        return "admin/building/list";
    }

    /***
     * 楼栋添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("beadHoustList",beadHouseService.findByStatus(BeadHouse.STATUS_NORMAL));

        return "admin/building/add";
    }

    /***
     * 添加楼栋操作
     * @param building
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(Building building){
        CodeMsg validate = ValidateEntityUtil.validate(building);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(isExistName(building.getName(),building.getId())){
            return Result.error(CodeMsg.ADMIN_BUILDING_NAME_ERROR);
        }
        if(buildingService.save(building)==null){
            return Result.error(CodeMsg.ADMIN_BUILDING_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑楼栋页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("building",buildingService.findById(id));
        model.addAttribute("beadHoustList",beadHouseService.findByStatus(BeadHouse.STATUS_NORMAL));

        return "admin/building/edit";
    }


    /***
     * 编辑楼栋操作
     * @param building
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Building building){
        CodeMsg validate = ValidateEntityUtil.validate(building);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }
        if(isExistName(building.getName(),building.getId())){
            return Result.error(CodeMsg.ADMIN_BUILDING_NAME_ERROR);
        }
        Building byId = buildingService.findById(building.getId());
        if(byId==null){
            return Result.error(CodeMsg.ADMIN_BUILDING_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(building,byId,"id","createTime","updateTime");
        if(buildingService.save(byId)==null){
            return Result.error(CodeMsg.ADMIN_BUILDING_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 楼栋删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            buildingService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_BUILDING_DELETE_ERROR);
        }
        return  Result.success(true);
    }

    /**
     * 检查名称是否存在
     * @param name
     * @param id
     * @return
     */
    public boolean isExistName(String name,Long id){
        Building byName = buildingService.findByName(name);
        if(byName!=null){
            if(!byName.getId().equals(id)){
                return true;
            }
        }
        return false;

    }
}
