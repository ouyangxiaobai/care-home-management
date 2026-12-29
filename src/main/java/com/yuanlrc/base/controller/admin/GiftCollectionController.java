package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.GiftCollection;
import com.yuanlrc.base.entity.admin.Redeem;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.service.admin.BeadHouseService;
import com.yuanlrc.base.service.admin.GiftCollectionService;
import com.yuanlrc.base.service.admin.RedeemService;
import com.yuanlrc.base.service.admin.UserService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 礼品兑换记录Controller
 */
@RequestMapping("/admin/gift_collection")
@Controller
public class GiftCollectionController {


    @Autowired
    private GiftCollectionService giftCollectionService;

    @Autowired
    private RedeemService redeemService;

    @Autowired
    private UserService userService;

    /**
     * 前往礼品兑换记录管理页面
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, GiftCollection giftCollection, PageBean<GiftCollection> pageBean){

        model.addAttribute("title","礼品兑换记录列表");
        model.addAttribute("pageBean",giftCollectionService.findList(giftCollection,pageBean));
        model.addAttribute("name",giftCollection.getUser()==null?"":giftCollection.getUser().getName());
        return "admin/gift_collection/list";
    }

    /***
     * 礼品兑换记录添加页面
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model){
        return "admin/gift_collection/add";
    }

    /***
     * 添加礼品兑换记录操作
     * @param giftCollection
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(GiftCollection giftCollection){
        Long id = giftCollection.getRid();
        Redeem redeem = redeemService.findById(id);
        User loginedUser = SessionUtil.getLoginedUser();
        User user = userService.findById(loginedUser.getId());
        int userIntegral = user.getIntegral();
        int integral1 = redeem.getIntegral();
        if(userIntegral<integral1){
            return Result.error(CodeMsg.ADMIN_GIFT_COLLECTION_USER_INTEGRAL_ERROR);
        }
        giftCollection.setRedeem(redeem);
        giftCollection.setUser(user);
        giftCollection.setIntegral(integral1);
        if(!giftCollectionService.save(giftCollection)){
            return Result.error(CodeMsg.ADMIN_GIFT_COLLECTION_ADD_ERROR);
        }
        return Result.success(true);
    }


    /***
     * 编辑礼品兑换记录页面
     * @param model
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(Model model, @RequestParam(name = "id")Long id){
        model.addAttribute("giftCollection",giftCollectionService.findById(id));
        return "admin/gift_collection/edit";
    }


    /**
     * 礼品兑换记录删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam(name = "id")Long id){
        try {
            giftCollectionService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_GIFT_COLLECTION_DELETE_ERROR);
        }
        return  Result.success(true);
    }


}
