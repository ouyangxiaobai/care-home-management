package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.UserDao;
import com.yuanlrc.base.dao.admin.UserDao;
import com.yuanlrc.base.entity.admin.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.transaction.Transactional;
import java.util.List;

/***
 * 用户业务逻辑层
 */
@Service
public class UserService {

    @Autowired
    private UserDao userDao;

    /**
     * 添加/编辑用户操作
     * 如果有id就是编辑 没有id就是添加
     */
    public  User save(User user){
        return userDao.save(user);
    }


    /**
     * 删除用户操作
     * @param id
     */
    public void deleteById(Long id){
         userDao.deleteById(id);
    }

    /**
     * 分页查询用户列表
     * @param user
     * @param pageBean
     * @return
     */
    public PageBean<User> findList(User user,PageBean<User> pageBean){
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 用户实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        matcher = matcher.withIgnorePaths("status","sex","integral");
        Example<User> example = Example.of(user, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<User> all = userDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }



    /**
     * 分页查询用户列表
     * @param user
     * @param pageBean
     * @return
     */
    public PageBean<User> findVolunteerList(User user,PageBean<User> pageBean){

        Specification<User> userSpecification = new Specification<User>() {
            @Override
            public Predicate toPredicate(Root root, CriteriaQuery criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.equal(root.get("role").get("id"), 3L);
                Predicate name = criteriaBuilder.like(root.get("name"), "%" + (user.getName() == null ? "" : user.getName()) + "%");
                predicate = criteriaBuilder.and(predicate, name);
                return predicate;
            }
        };
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<User> all = userDao.findAll(userSpecification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }

    /**
     * 查询所有用户
     * @return
     */
    public List<User> findAll(){
        return userDao.findAll();
    }

    /**
     * 根据用户id查询用户
     * @param id
     * @return
     */
    public User findById(Long id){
        return userDao.find(id);
    }


    /**
     * 根据用户名称查询用户
     * @param name
     * @return
     */
    public User findByName(String name){
        return userDao.findByName(name);
    }

    /**
     * 判断用户名称是否存在
     * @param name
     * @param id
     * @return
     */
    public boolean isExistName(String name,Long id){
        User byName = userDao.findByName(name);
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
     * 用户总数
     * @return
     */
    public long total(){
        return userDao.count();
    }


    /**
     * 根据角色Id查询用户
     * @param roleId
     * @return
     */
    public List<User> findByRoleId(Long roleId){
        return userDao.findByRoleId(roleId);
    }



    /**
     * 根据id更新积分
     * @param id
     * @param integral
     * @return
     */
    public int updateIntegral(Long id, int integral){
        return userDao.updateIntegral(id,integral);
    }
}
