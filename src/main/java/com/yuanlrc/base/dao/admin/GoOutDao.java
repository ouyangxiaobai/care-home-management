package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.CheckIn;
import com.yuanlrc.base.entity.admin.GoOut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;

/**
 * 外出Dao层
 */
@Repository
public interface GoOutDao extends JpaRepository<GoOut,Long>, JpaSpecificationExecutor<GoOut> {

    /**
     * 根据id查询外出 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select g from GoOut g where g.id=:id")
    public GoOut find(@Param("id") Long id);



}
