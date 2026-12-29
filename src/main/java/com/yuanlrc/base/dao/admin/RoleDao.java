package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Role;
import com.yuanlrc.base.entity.admin.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 角色Dao层
 */
@Repository
public interface RoleDao extends JpaRepository<Role,Long> {

    /**
     * 根据id查询角色 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select r from Role r where r.id=:id")
    public Role find(@Param("id") Long id);


    /**
     * 根据角色名称查询角色
     * @param name
     * @return
     */
    public Role findByName(@Param("name") String name);

}
