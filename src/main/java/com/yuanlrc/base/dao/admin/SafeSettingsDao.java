package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.SafeSettings;
import com.yuanlrc.base.entity.admin.SiteSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 安全设置Dao层
 */
@Repository
public interface SafeSettingsDao extends JpaRepository<SafeSettings,Long> {

    /**
     * 根据id查询安全设置 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select s from SafeSettings s where s.id=:id")
    public SafeSettings find(@Param("id") Long id);


    /**
     * 查询第一条数据
     * @return
     */
    @Query(value ="select * from ylrc_safe_settings limit 0,1",nativeQuery = true)
    public SafeSettings findTop1();
}
