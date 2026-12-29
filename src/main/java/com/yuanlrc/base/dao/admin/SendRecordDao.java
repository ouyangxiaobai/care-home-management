package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.SendRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 派出志愿者记录Dao层
 */
@Repository
public interface SendRecordDao extends JpaRepository<SendRecord,Long>, JpaSpecificationExecutor<SendRecord> {

    /**
     * 根据id查询派出志愿者记录 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select s from SendRecord s where s.id=:id")
    public SendRecord find(@Param("id") Long id);


    /**
     * 根据状态查询派出志愿者记录
     * @param status
     * @return
     */
    public List<SendRecord> findByStatus(@Param("status") int status);

    /**
     * 根据id更新状态
     * @param id
     * @param status
     * @return
     */
    @Transactional
    @Modifying
    @Query(value = "update ylrc_send_record set status=:status where id=:id",nativeQuery = true)
    public int updateStatus(@Param("id") Long id, @Param("status") int status);


}
