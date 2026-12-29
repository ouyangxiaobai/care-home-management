package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.*;
import com.yuanlrc.base.entity.admin.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.transaction.Transactional;
import java.util.List;

/***
 * 来访业务逻辑层
 */
@Service
public class VisitService {

   @Autowired
   private VisitDao visitDao;

    /**
     * 添加/编辑来访操作
     * 如果有id就是编辑 没有id就是添加
     */
    public Visit save(Visit visit){
        return visitDao.save(visit);
    }

    /**
     * 根据id查询来访
     *
     * @param id
     * @return
     */
    public Visit findById(Long id) {
        return visitDao.find(id);
    }

    /**
     * 分页查询来访列表
     * @param visit
     * @param pageBean
     * @return
     */
    public PageBean<Visit> findList(Visit visit, PageBean<Visit> pageBean) {
        Specification<Visit> specification = new Specification<Visit>() {
            @Override
            public Predicate toPredicate(Root<Visit> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("name"), "%" + (visit.getName() == null?""  : visit.getName()) + "%");
                return predicate;
            }
        };
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<Visit> all = visitDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有来访
     *
     * @return
     */
    public List<Visit> findAll() {
        return visitDao.findAll();
    }

    /**
     * 删除来访操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        visitDao.deleteById(id);
    }


    /**
     * 查询所有来访个数
     *
     * @return
     */
    public long total() {
        return visitDao.count();
    }


}
