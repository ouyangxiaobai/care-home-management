package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.CostScheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 费用方案Dao层
 */
@Repository
public interface CostSchemeDao extends JpaRepository<CostScheme,Long> {

    /**
     * 根据id查询费用方案 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select c from CostScheme c where c.id=:id")
    public CostScheme find(@Param("id") Long id);

    /**
     * 根据名称查询费用方案
     * @param name
     * @return
     */
    public CostScheme findByName(@Param("name") String name);

    /**
     * 根据状态查询费用方案
     * @param status
     * @return
     */
    public List<CostScheme> findByStatus(@Param("status") int status);


    /**
     * 根据id更新选择人数
     * @param id
     * @return
     */
    @Modifying
    @Transactional
    @Query(value = "update ylrc_cost_scheme set select_number=:selectNumber where id=:id",nativeQuery = true)
    public int updateSelectNumber(@Param("id")Long id,@Param("selectNumber")int selectNumber);

}
