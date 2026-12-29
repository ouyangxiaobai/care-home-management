package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.OldPeople;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 老年人Dao层
 */
@Repository
public interface OldPeopleDao extends JpaRepository<OldPeople,Long>, JpaSpecificationExecutor<OldPeople> {

    /**
     * 根据id查询老年人 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select o from OldPeople o where o.id=:id")
    public OldPeople find(@Param("id") Long id);


    /**
     * 根据名称查询老年人
     * @param name
     * @return
     */
    public OldPeople findByName(@Param("name") String name);


    /**
     * 根据状态查询老年人
     * @param status
     * @return
     */
    public List<OldPeople> findByStatus(@Param("status")int status);


    /**
     * 根据状态查询老年人
     * @param status
     * @return
     */
    public List<OldPeople> findByStatusNot(@Param("status")int status);

    /**
     * 根据id更新老人状态
     * @param id
     * @return
     */
    @Modifying
    @Transactional
    @Query(value = "update ylrc_old_people set status=:status where id=:id",nativeQuery = true)
    public int updateStatus(@Param("id")Long id,@Param("status")int status);

}
