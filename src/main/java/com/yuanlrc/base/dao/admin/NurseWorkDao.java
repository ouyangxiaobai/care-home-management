package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.NurseWork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 护工Dao层
 */
@Repository
public interface NurseWorkDao extends JpaRepository<NurseWork,Long> {

    /**
     * 根据id查询护工 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select n from NurseWork n where n.id=:id")
    public NurseWork find(@Param("id") Long id);


    /**
     * 根据名称查询护工
     * @param name
     * @return
     */
    public NurseWork findByName(@Param("name") String name);


    /**
     * 根据状态查询护工
     * @param status
     * @return
     */
    public List<NurseWork> findByStatus(@Param("status") int status);

}
