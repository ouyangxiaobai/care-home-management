package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Role;
import com.yuanlrc.base.entity.admin.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 用户Dao层
 */
@Repository
public interface UserDao extends JpaRepository<User,Long>, JpaSpecificationExecutor<User> {

    /**
     * 根据id查询用户 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select u from User u where u.id=:id")
    public User find(@Param("id") Long id);


    /**
     * 根据用户名称查询用户
     * @param name
     * @return
     */
    public User findByName(@Param("name") String name);


    /**
     * 根据角色Id查询用户
     * @param roleId
     * @return
     */
    public List<User> findByRoleId(@Param("roleId")Long roleId);



    /**
     * 根据id更新积分
     * @param id
     * @param integral
     * @return
     */
    @Transactional
    @Modifying
    @Query(value = "update ylrc_user set integral=:integral where id=:id",nativeQuery = true)
    public int updateIntegral(@Param("id") Long id, @Param("integral") int integral);
}
