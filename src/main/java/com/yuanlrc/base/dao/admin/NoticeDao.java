package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Notice;
import com.yuanlrc.base.entity.admin.SafeSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 公告Dao层
 */
@Repository
public interface NoticeDao extends JpaRepository<Notice,Long> {

    /**
     * 根据id查询公告 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select n from Notice n where n.id=:id")
    public Notice find(@Param("id") Long id);


}
