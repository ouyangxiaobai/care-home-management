package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.CheckIn;
import com.yuanlrc.base.entity.admin.TransferRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 转房记录Dao层
 */
@Repository
public interface TransferRoomDao extends JpaRepository<TransferRoom,Long>, JpaSpecificationExecutor<TransferRoom> {

    /**
     * 根据id查询转房记录 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select t from TransferRoom t where t.id=:id")
    public TransferRoom find(@Param("id") Long id);


    /**
     * 根据老人id查询是否有转房记录
     * @param oldPeoPleId
     * @return
     */
    public TransferRoom findByOldPeopleId(@Param("old_people_id")Long oldPeoPleId);

}
