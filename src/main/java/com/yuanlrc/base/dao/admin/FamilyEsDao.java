package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.FamilyEs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 家庭代管Dao层
 */
@Repository
public interface FamilyEsDao extends JpaRepository<FamilyEs,Long>, JpaSpecificationExecutor<FamilyEs> {

    /**
     * 根据id查询家庭代管 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select f from FamilyEs f where f.id=:id")
    public FamilyEs find(@Param("id") Long id);



    /**
     * 根据状态查询家庭代管
     * @param status
     * @return
     */
    public List<BeadHouse> findByStatus(@Param("status") int status);

}
