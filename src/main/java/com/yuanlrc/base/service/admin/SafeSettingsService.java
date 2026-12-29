package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.dao.admin.SafeSettingsDao;
import com.yuanlrc.base.entity.admin.SafeSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/***
 * 安全设置业务逻辑层
 */
@Service
public class SafeSettingsService {

    @Autowired
    private SafeSettingsDao safeSettingsDao;

    /**
     * 添加/编辑安全设置操作
     * 如果有id就是编辑 没有id就是添加
     */
    public SafeSettings save(SafeSettings safeSettings){
        return safeSettingsDao.save(safeSettings);
    }

    /**
     * 根据id查询安全设置
     * @param id
     * @return
     */
    public SafeSettings findById(Long id){
        return safeSettingsDao.find(id);
    }

    /**
     * 查询第一条数据
     * @return
     */
    public SafeSettings findTop1(){
        return safeSettingsDao.findTop1();
    }
}
