package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.OldPeopleDao;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.OldPeople;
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
 * 老年人业务逻辑层
 */
@Service
public class OldPeopleService {

    @Autowired
    private OldPeopleDao oldPeopleDao;

    /**
     * 添加/编辑老年人操作
     * 如果有id就是编辑 没有id就是添加
     */
    public OldPeople save(OldPeople oldPeople) {
        return oldPeopleDao.save(oldPeople);
    }

    /**
     * 根据id查询老年人
     *
     * @param id
     * @return
     */
    public OldPeople findById(Long id) {
        return oldPeopleDao.find(id);
    }

    /**
     * 分页查询老年人列表
     *
     * @param oldPeople
     * @param pageBean
     * @return
     */
    public PageBean<OldPeople> findList(OldPeople oldPeople, PageBean<OldPeople> pageBean) {


        Specification<OldPeople> specification = new Specification<OldPeople>() {
            @Override
            public Predicate toPredicate(Root<OldPeople> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("name"), "%" + (oldPeople.getName() == null ? "" : oldPeople.getName()) + "%");
                return predicate;
            }
        };
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<OldPeople> all = oldPeopleDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有老年人
     *
     * @return
     */
    public List<OldPeople> findAll() {
        return oldPeopleDao.findAll();
    }

    /**
     * 删除老年人操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        oldPeopleDao.deleteById(id);
    }


    /**
     * 查询所有老年人个数
     *
     * @return
     */
    public long total() {
        return oldPeopleDao.count();
    }

    /**
     * 根据名称查询老年人
     *
     * @param name
     * @return
     */
    public OldPeople findByName(String name) {
        return oldPeopleDao.findByName(name);
    }


    /**
     * 根据状态查询老年人
     *
     * @param status
     * @return
     */
    public List<OldPeople> findByStatus(int status) {
        return oldPeopleDao.findByStatus(status);
    }

    /**
     * 根据id更新老人状态
     *
     * @param id
     * @return
     */
    public int updateStatus(Long id, int status) {
        return oldPeopleDao.updateStatus(id, status);
    }


    /**
     * 根据状态查询老年人
     *
     * @param status
     * @return
     */
    public List<OldPeople> findByStatusNot(int status) {
        return oldPeopleDao.findByStatusNot(status);
    }

}
