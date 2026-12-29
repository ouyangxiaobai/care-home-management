package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.SiteSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 网站设置Dao层
 */
@Repository
public interface SiteSettingsDao extends JpaRepository<SiteSettings,Long> {

    /**
     * 根据id查询网站设置 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select s from SiteSettings s where s.id=:id")
    public SiteSettings find(@Param("id") Long id);


    /**
     * 查询第一条数据
     * @return
     */
    @Query(value ="select * from ylrc_site_settings limit 0,1",nativeQuery = true)
    public SiteSettings findTop1();
}
