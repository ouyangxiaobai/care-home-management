package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.MailSettings;
import com.yuanlrc.base.entity.admin.MailSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 邮箱设置Dao层
 */
@Repository
public interface MailSettingsDao extends JpaRepository<MailSettings,Long> {

    /**
     * 根据id查询邮箱设置 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select m from MailSettings m where m.id=:id")
    public MailSettings find(@Param("id") Long id);


    /**
     * 查询第一条数据
     * @return
     */
    @Query(value ="select * from ylrc_mail_settings limit 0,1",nativeQuery = true)
    public MailSettings findTop1();
}
