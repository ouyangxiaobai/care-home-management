package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Building;
import com.yuanlrc.base.entity.admin.GiftCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 礼品领取Dao层
 */
@Repository
public interface GiftCollectionDao extends JpaRepository<GiftCollection,Long>, JpaSpecificationExecutor<GiftCollection> {

    /**
     * 根据id查询礼品领取 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select g from GiftCollection g where g.id=:id")
    public GiftCollection find(@Param("id") Long id);


}



