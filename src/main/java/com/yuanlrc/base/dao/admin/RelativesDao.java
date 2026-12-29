package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.OldPeople;
import com.yuanlrc.base.entity.admin.Relatives;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 亲属Dao层
 */
@Repository
public interface RelativesDao extends JpaRepository<Relatives,Long>, JpaSpecificationExecutor<Relatives> {

    /**
     * 根据id查询亲属 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select r from Relatives r where r.id=:id")
    public Relatives find(@Param("id") Long id);


    /**
     * 根据名称查询亲属
     * @param name
     * @return
     */
    public Relatives findByName(@Param("name") String name);


    /**
     * 根据老人id获取亲属列表
     * @param oid
     * @return
     */
    public List<Relatives> findByOldPeopleId(@Param("oid")Long oid);

}
