package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Redeem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 积分兑换Dao层
 */
@Repository
public interface RedeemDao extends JpaRepository<Redeem,Long> {

    /**
     * 根据id查询积分兑换 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select r from Redeem r where r.id=:id")
    public Redeem find(@Param("id") Long id);


    /**
     * 根据名称查询积分兑换
     * @param name
     * @return
     */
    public Redeem findByName(@Param("name") String name);


    /**
     * 根据状态查询积分兑换
     * @param status
     * @return
     */
    public List<Redeem> findByStatus(@Param("status") int status);

}
