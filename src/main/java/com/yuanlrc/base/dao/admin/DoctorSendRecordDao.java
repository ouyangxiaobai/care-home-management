package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Doctor;
import com.yuanlrc.base.entity.admin.DoctorSendRecord;
import com.yuanlrc.base.entity.admin.SendRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 派出医生记录Dao层
 */
@Repository
public interface DoctorSendRecordDao extends JpaRepository<DoctorSendRecord,Long>, JpaSpecificationExecutor<DoctorSendRecord> {

    /**
     * 根据id查询派出医生记录 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select d from DoctorSendRecord d where d.id=:id")
    public DoctorSendRecord find(@Param("id") Long id);


    /**
     * 根据状态查询派出医生记录
     * @param status
     * @return
     */
    public List<DoctorSendRecord> findByStatus(@Param("status") int status);

}
