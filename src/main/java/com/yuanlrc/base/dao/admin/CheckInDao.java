package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.CheckIn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 入住Dao层
 */
@Repository
public interface CheckInDao extends JpaRepository<CheckIn,Long>, JpaSpecificationExecutor<CheckIn> {

    /**
     * 根据id查询入住 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select c from CheckIn c where c.id=:id")
    public CheckIn find(@Param("id") Long id);


    /**
     * 根据id更新状态
     * @param id
     * @param status
     * @return
     */
    @Transactional
    @Modifying
    @Query(value = "update ylrc_check_in set status=:status where id=:id",nativeQuery = true)
    public int updateStatus(@Param("id")Long id,@Param("status")int status);

}
