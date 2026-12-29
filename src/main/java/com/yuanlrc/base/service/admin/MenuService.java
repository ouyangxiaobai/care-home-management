package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.dao.admin.MenuDao;
import com.yuanlrc.base.entity.admin.Menu;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/***
 * 菜单业务逻辑层
 */
@Service
public class MenuService  {

    @Autowired
    private MenuDao menuDao;

    /**
     * 添加/编辑菜单操作
     * 如果有id就是编辑 没有id就是添加
     */
    public  Menu save(Menu menu){

        return menuDao.save(menu);
    }


    /**
     * 删除菜单操作
     * @param id
     */
    public void deleteById(Long id){
         menuDao.deleteById(id);
    }

    /**
     * 查询所有菜单
     * @return
     */
    public List<Menu> findAll(){
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        return menuDao.findAll(sort);
    }

    /**
     * 根据菜单id查询菜单
     * @param id
     * @return
     */
    public Menu findById(Long id){
        return menuDao.find(id);
    }


    /**
     * 根据菜单名称查询菜单
     * @param name
     * @return
     */
    public Menu findByName(String name){
        return menuDao.findByName(name);
    }

    /**
     * 批量删除菜单
     * @param ids
     */
    public void deleteByIds(List<Long> ids){
        menuDao.deleteByIds(ids);
    }

    public void delete(List<Menu> id){
        menuDao.deleteInBatch(id);
    }
}
