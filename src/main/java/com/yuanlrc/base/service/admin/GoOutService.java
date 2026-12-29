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
 * 外出业务逻辑层
 */
@Service
public class GoOutService {

    @Autowired
    private GoOutDao goOutDao;

    @Autowired
    private OldPeopleDao oldPeopleDao;

    /**
     * 添加/编辑外出操作
     * 如果有id就是编辑 没有id就是添加
     */

    @Transactional
    public boolean save(GoOut goOut) {
        try {
            goOutDao.save(goOut);
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
        return true;
    }

    /**
     * 根据id查询外出
     *
     * @param id
     * @return
     */
    public GoOut findById(Long id) {
        return goOutDao.find(id);
    }

    /**
     * 分页查询外出列表
     *
     * @param goOut
     * @param pageBean
     * @return
     */
    public PageBean<GoOut> findList(GoOut goOut, PageBean<GoOut> pageBean) {
        Specification<GoOut> specification = new Specification<GoOut>() {
            @Override
            public Predicate toPredicate(Root<GoOut> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("oldPeople").get("name"), "%" + (goOut.getOldPeople() == null?""  : goOut.getOldPeople().getName()) + "%");
                return predicate;
            }
        };
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<GoOut> all = goOutDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有外出
     *
     * @return
     */
    public List<GoOut> findAll() {
        return goOutDao.findAll();
    }

    /**
     * 删除外出操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        goOutDao.deleteById(id);
    }


    /**
     * 查询所有外出个数
     *
     * @return
     */
    public long total() {
        return goOutDao.count();
    }

}
