package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 菜单Dao层
 */
@Repository
public interface MenuDao extends JpaRepository<Menu,Long> {

    /**
     * 根据id查询菜单 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select m from Menu m where m.id=:id")
    public Menu find(@Param("id")Long id);


    /**
     * 根据菜单名称查询菜单
     * @param name
     * @return
     */
    public Menu findByName(@Param("name")String name);

    /**
     * 批量删除菜单
     * @param ids
     */
    @Transactional
    @Modifying
    @Query("delete from Menu where id in (:ids)")
    public void deleteByIds(@Param("ids") List<Long> ids);
}
