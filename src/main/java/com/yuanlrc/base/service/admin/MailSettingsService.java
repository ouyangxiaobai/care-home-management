package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.dao.admin.MailSettingsDao;
import com.yuanlrc.base.dao.admin.MailSettingsDao;
import com.yuanlrc.base.entity.admin.MailSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/***
 * 邮箱设置业务逻辑层
 */
@Service
public class MailSettingsService {

    @Autowired
    private MailSettingsDao mailSettingsDao;

    /**
     * 添加/编辑邮箱设置操作
     * 如果有id就是编辑 没有id就是添加
     */
    public MailSettings save(MailSettings mailSettings){
        return mailSettingsDao.save(mailSettings);
    }

    /**
     * 根据id查询邮箱设置
     * @param id
     * @return
     */
    public MailSettings findById(Long id){
        return mailSettingsDao.find(id);
    }

    /**
     * 查询第一条数据
     * @return
     */
    public MailSettings findTop1(){
        return mailSettingsDao.findTop1();
    }
}
