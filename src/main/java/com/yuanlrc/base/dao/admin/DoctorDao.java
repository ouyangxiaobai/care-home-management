package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.print.Doc;
import java.util.List;

/**
 * 医生Dao层
 */
@Repository
public interface DoctorDao extends JpaRepository<Doctor,Long>, JpaSpecificationExecutor<Doctor> {

    /**
     * 根据id查询医生 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select d from Doctor d where d.id=:id")
    public Doctor find(@Param("id") Long id);


    /**
     * 根据名称查询医生
     * @param name
     * @return
     */
    public Doctor findByName(@Param("name") String name);


    /**
     * 根据状态查询医生
     * @param status
     * @return
     */
    public List<Doctor> findByStatus(@Param("status") int status);

}
