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
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.List;

/***
 * 家庭代管业务逻辑层
 */
@Service
public class FamilyEsService {

    @Autowired
    private FamilyEsDao familyEsDao;


    @Autowired
    private CostSchemeDao costSchemeDao;
    /**
     * 添加/编辑家庭代管操作
     * 如果有id就是编辑 没有id就是添加
     */
    @Transactional
    public boolean save(FamilyEs familyEs){
        try {
            Long id = familyEs.getCostScheme().getId();
            CostScheme costScheme = costSchemeDao.find(id);
            costSchemeDao.updateSelectNumber(id,costScheme.getSelectNumber()+1);
            familyEsDao.save(familyEs);
        }catch (Exception e){
            return false;
        }
        return  true;
    }

    /**
     * 根据id查询家庭代管
     *
     * @param id
     * @return
     */
    public FamilyEs findById(Long id) {
        return familyEsDao.find(id);
    }

    /**
     * 分页查询家庭代管列表
     *
     * @param familyEs
     * @param pageBean
     * @return
     */
    public PageBean<FamilyEs> findList(FamilyEs familyEs, PageBean<FamilyEs> pageBean) {
        Specification<FamilyEs> specification = new Specification<FamilyEs>() {
            @Override
            public Predicate toPredicate(Root<FamilyEs> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("oldPeople").get("name"), "%" + (familyEs.getOldPeople() == null?""  : familyEs.getOldPeople().getName()) + "%");
                return predicate;
            }
        };
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<FamilyEs> all = familyEsDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有家庭代管
     *
     * @return
     */
    public List<FamilyEs> findAll() {
        return familyEsDao.findAll();
    }


    /**
     * 删除家庭代管操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        familyEsDao.deleteById(id);
    }


    /**
     * 查询所有家庭代管个数
     *
     * @return
     */
    public long total() {
        return familyEsDao.count();
    }


}
