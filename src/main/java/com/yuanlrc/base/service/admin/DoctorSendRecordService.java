package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.DoctorDao;
import com.yuanlrc.base.dao.admin.DoctorSendRecordDao;
import com.yuanlrc.base.dao.admin.SendRecordDao;
import com.yuanlrc.base.dao.admin.UserDao;
import com.yuanlrc.base.entity.admin.Doctor;
import com.yuanlrc.base.entity.admin.DoctorSendRecord;
import com.yuanlrc.base.entity.admin.SendRecord;
import com.yuanlrc.base.entity.admin.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.List;

/***
 * 派出医生记录业务逻辑层
 */
@Service
public class DoctorSendRecordService {

    @Autowired
    private EmailService emailService;
    @Autowired
    private DoctorSendRecordDao doctorSendRecordDao;

    @Autowired
    private DoctorDao doctorDao;

    /**
     * 添加/编辑派出医生记录操作
     * 如果有id就是编辑 没有id就是添加
     */
    public DoctorSendRecord save(DoctorSendRecord doctorSendRecord) {
        Long id = doctorSendRecord.getDoctor().getId();
        Doctor doctor = doctorDao.find(id);
        if(doctorSendRecord.getStatus()==DoctorSendRecord.STATUS_NOT_COMPLETE){
            emailService.sendSimpleMail(doctor.getEmail(), "派单通知", "医生有单了有单了！");
        }
        return doctorSendRecordDao.save(doctorSendRecord);
    }

    /**
     * 根据id查询派出医生记录
     *
     * @param id
     * @return
     */
    public DoctorSendRecord findById(Long id) {
        return doctorSendRecordDao.find(id);
    }

    /**
     * 分页查询派出医生记录列表
     *
     * @param doctorSendRecord
     * @param pageBean
     * @return
     */
    public PageBean<DoctorSendRecord> findList(DoctorSendRecord doctorSendRecord, PageBean<DoctorSendRecord> pageBean) {

        Specification<DoctorSendRecord> specification = new Specification<DoctorSendRecord>() {
            @Override
            public Predicate toPredicate(Root<DoctorSendRecord> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("doctor").get("name"), "%" + (doctorSendRecord.getDoctor() == null ? "" : doctorSendRecord.getDoctor().getName()) + "%");
                return predicate;
            }
        };

        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<DoctorSendRecord> all = doctorSendRecordDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有派出医生记录
     *
     * @return
     */
    public List<DoctorSendRecord> findAll() {
        return doctorSendRecordDao.findAll();
    }

    public List<DoctorSendRecord> findByStatus(int status) {
        return doctorSendRecordDao.findByStatus(status);
    }

    /**
     * 删除派出医生记录操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        doctorSendRecordDao.deleteById(id);
    }


    /**
     * 查询所有派出医生记录个数
     *
     * @return
     */
    public long total() {
        return doctorSendRecordDao.count();
    }


}
