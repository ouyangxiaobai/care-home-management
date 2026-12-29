package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.SiteSettingsDao;
import com.yuanlrc.base.dao.admin.SiteSettingsDao;
import com.yuanlrc.base.entity.admin.SiteSettings;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.util.IpUtil;
import com.yuanlrc.base.util.SessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;

import java.net.UnknownHostException;
import java.util.List;

/***
 * 网站设置业务逻辑层
 */
@Service
public class SiteSettingsService {

    @Autowired
    private SiteSettingsDao siteSettingsDao;

    /**
     * 添加/编辑网站设置操作
     * 如果有id就是编辑 没有id就是添加
     */
    public SiteSettings save(SiteSettings siteSettings){
        return siteSettingsDao.save(siteSettings);
    }

    /**
     * 根据id查询网站设置
     * @param id
     * @return
     */
    public SiteSettings findById(Long id){
        return siteSettingsDao.find(id);
    }

    /**
     * 查询第一条数据
     * @return
     */
    public SiteSettings findTop1(){
        return siteSettingsDao.findTop1();
    }
}
