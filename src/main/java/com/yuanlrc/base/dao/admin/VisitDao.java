package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.CheckIn;
import com.yuanlrc.base.entity.admin.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;

/**
 * 来访Dao层
 */
@Repository
public interface VisitDao extends JpaRepository<Visit,Long>, JpaSpecificationExecutor<Visit> {

    /**
     * 根据id查询来访 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select v from Visit v where v.id=:id")
    public Visit find(@Param("id") Long id);



}
