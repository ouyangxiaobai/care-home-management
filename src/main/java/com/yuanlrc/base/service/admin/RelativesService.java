package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.OldPeopleDao;
import com.yuanlrc.base.dao.admin.RelativesDao;
import com.yuanlrc.base.entity.admin.OldPeople;
import com.yuanlrc.base.entity.admin.Relatives;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.List;

/***
 * 亲属业务逻辑层
 */
@Service
public class RelativesService {

    @Autowired
    private RelativesDao relativesDao;

    /**
     * 添加/编辑亲属操作
     * 如果有id就是编辑 没有id就是添加
     */
    public Relatives save(Relatives relatives) {
        return relativesDao.save(relatives);
    }

    /**
     * 根据id查询亲属
     *
     * @param id
     * @return
     */
    public Relatives findById(Long id) {
        return relativesDao.find(id);
    }

    /**
     * 分页查询亲属列表
     *
     * @param relatives
     * @param pageBean
     * @return
     */
    public PageBean<Relatives> findList(Relatives relatives, PageBean<Relatives> pageBean) {

        Specification<Relatives> specification = new Specification<Relatives>() {
            @Override
            public Predicate toPredicate(Root<Relatives> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("name"), "%" + (relatives.getName() == null ? "" : relatives.getName()) + "%");
                if(relatives.getOldPeople()!=null){
                    Predicate equal = criteriaBuilder.equal(root.get("oldPeople").get("id"), relatives.getOldPeople().getId());
                    predicate= criteriaBuilder.and(predicate, equal);
                }
                return predicate;
            }
        };
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<Relatives> all = relativesDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有亲属
     *
     * @return
     */
    public List<Relatives> findAll() {
        return relativesDao.findAll();
    }

    /**
     * 删除亲属操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        relativesDao.deleteById(id);
    }


    /**
     * 查询所有亲属个数
     *
     * @return
     */
    public long total() {
        return relativesDao.count();
    }

    /**
     * 根据名称查询亲属
     *
     * @param name
     * @return
     */
    public Relatives findByName(String name) {
        return relativesDao.findByName(name);
    }


    /**
     * 根据老人id获取亲属列表
     * @param oid
     * @return
     */
    public List<Relatives> findByOldPeopleId(Long oid){
        return relativesDao.findByOldPeopleId(oid);
    }

}
