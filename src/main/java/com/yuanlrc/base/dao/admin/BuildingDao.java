package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Building;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 楼栋Dao层
 */
@Repository
public interface BuildingDao extends JpaRepository<Building,Long> {

    /**
     * 根据id查询楼栋 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select b from Building b where b.id=:id")
    public Building find(@Param("id") Long id);


    /**
     * 根据标题查询楼栋
     * @param name
     * @return
     */
    public Building findByName(@Param("name") String name);


    /**
     * 根据养老院id查询楼栋
     * @param hid
     * @return
     */
    public List<Building> findByBeadHouseId(@Param("hid")Long hid);
}



