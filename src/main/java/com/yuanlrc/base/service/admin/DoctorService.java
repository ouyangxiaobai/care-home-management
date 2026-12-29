package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.BeadHouseDao;
import com.yuanlrc.base.dao.admin.DoctorDao;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.List;

/***
 * 医生业务逻辑层
 */
@Service
public class DoctorService {

    @Autowired
    private DoctorDao doctorDao;

    /**
     * 添加/编辑医生操作
     * 如果有id就是编辑 没有id就是添加
     */
    public Doctor save(Doctor doctor){
        return doctorDao.save(doctor);
    }

    /**
     * 根据id查询医生
     * @param id
     * @return
     */
    public Doctor findById(Long id){
        return doctorDao.find(id);
    }
    /**
     * 分页查询医生列表
     * @param doctor
     * @param pageBean
     * @return
     */
    public PageBean<Doctor> findList(Doctor doctor, PageBean<Doctor> pageBean){

        Specification<Doctor> specification = new Specification<Doctor>() {
            @Override
            public Predicate toPredicate(Root<Doctor> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("name"), "%" + (doctor.getName() == null ? "" : doctor.getName()) + "%");
                return predicate;
            }
        };
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<Doctor> all = doctorDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有医生
     * @return
     */
    public List<Doctor> findAll(){
        return doctorDao.findAll();
    }

    public List<Doctor> findByStatus(int status){
        return doctorDao.findByStatus(status);
    }

    /**
     * 删除医生操作
     * @param id
     */
    public void deleteById(Long id){
        doctorDao.deleteById(id);
    }


    /**
     * 查询所有医生个数
     * @return
     */
    public long total(){
        return doctorDao.count();
    }

    /**
     * 根据名称查询医生
     * @param title
     * @return
     */
    public Doctor findByName(String title){
        return doctorDao.findByName(title);
    }


}
