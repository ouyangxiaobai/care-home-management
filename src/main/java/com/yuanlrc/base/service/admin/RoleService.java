package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.RoleDao;
import com.yuanlrc.base.dao.admin.RoleDao;
import com.yuanlrc.base.entity.admin.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * 角色业务逻辑层
 */
@Service
public class RoleService {

    @Autowired
    private RoleDao roleDao;

    /**
     * 添加/编辑角色操作
     * 如果有id就是编辑 没有id就是添加
     */
    public  Role save(Role role){
        return roleDao.save(role);
    }


    /**
     * 删除角色操作
     * @param id
     */
    public void deleteById(Long id){
         roleDao.deleteById(id);
    }

    /**
     * 分页查询角色列表
     * @param role
     * @param pageBean
     * @return
     */
    public PageBean<Role> findList(Role role,PageBean<Role> pageBean){
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 角色实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        matcher = matcher.withIgnorePaths("status");
        Example<Role> example = Example.of(role, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<Role> all = roleDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }

    /**
     * 查询所有角色
     * @return
     */
    public List<Role> findAll(){
        return roleDao.findAll();
    }

    /**
     * 根据角色id查询角色
     * @param id
     * @return
     */
    public Role findById(Long id){
        return roleDao.find(id);
    }


    /**
     * 根据角色名称查询角色
     * @param name
     * @return
     */
    public Role findByName(String name){
        return roleDao.findByName(name);
    }

    /**
     * 判断角色名称是否存在
     * @param name
     * @param id
     * @return
     */
    public boolean isExistName(String name,Long id){
        Role byName = roleDao.findByName(name);
        if(byName!=null){
            //如果根据name在数据库中查询出来 那么说明存在
            //这里还要做一步排除自己本身 根据id排除
            if(!byName.getId().equals(id)){
                return true;
            }
        }
        return false;

    }

    /**
     * 查询总数
     * @return
     */
    public long total(){
        return roleDao.count();
    }
}
