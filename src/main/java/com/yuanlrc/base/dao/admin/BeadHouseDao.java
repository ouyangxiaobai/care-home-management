package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Notice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 养老院Dao层
 */
@Repository
public interface BeadHouseDao extends JpaRepository<BeadHouse,Long> {

    /**
     * 根据id查询养老院 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select b from BeadHouse b where b.id=:id")
    public BeadHouse find(@Param("id") Long id);


    /**
     * 根据标题查询养老院
     * @param title
     * @return
     */
    public BeadHouse findByTitle(@Param("title")String title);


    /**
     * 根据状态查询养老院
     * @param status
     * @return
     */
    public List<BeadHouse> findByStatus(@Param("status")int status);

}
