package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.OperatorLog;
import com.yuanlrc.base.entity.admin.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 日志Dao层
 */
@Repository
public interface OperatorLogDao extends JpaRepository<OperatorLog,Long> {

    /**
     * 根据id查询日志 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select o from OperatorLog o where o.id=:id")
    public OperatorLog find(@Param("id") Long id);


}
