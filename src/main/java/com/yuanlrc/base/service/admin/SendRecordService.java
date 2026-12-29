package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.BeadHouseDao;
import com.yuanlrc.base.dao.admin.SendRecordDao;
import com.yuanlrc.base.dao.admin.UserDao;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.SendRecord;
import com.yuanlrc.base.entity.admin.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.transaction.Transactional;
import java.util.List;

/***
 * 派出志愿者记录业务逻辑层
 */
@Service
public class SendRecordService {

    @Autowired
    private EmailService emailService;
    @Autowired
    private SendRecordDao sendRecordDao;

    @Autowired
    private UserDao userDao;
    /**
     * 添加/编辑派出志愿者记录操作
     * 如果有id就是编辑 没有id就是添加
     */
    public SendRecord save(SendRecord sendRecord) {
        User user = userDao.find(sendRecord.getUser().getId());
        emailService.sendSimpleMail(user.getEmail(),"派单通知","有单了有单了！");
        return sendRecordDao.save(sendRecord);
    }

    /**
     * 根据id查询派出志愿者记录
     *
     * @param id
     * @return
     */
    public SendRecord findById(Long id) {
        return sendRecordDao.find(id);
    }

    /**
     * 分页查询派出志愿者记录列表
     *
     * @param sendRecord
     * @param pageBean
     * @return
     */
    public PageBean<SendRecord> findList(SendRecord sendRecord, PageBean<SendRecord> pageBean) {

        Specification<SendRecord> specification = new Specification<SendRecord>() {
            @Override
            public Predicate toPredicate(Root<SendRecord> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
//                Predicate predicate = criteriaBuilder.like(root.get("user").get("name"), "%" + (sendRecord.getUser() == null ? "" : sendRecord.getUser().getName()) + "%");
////                if(sendRecord.getUser().getRole().getId()==3L){
////                    Predicate equal = criteriaBuilder.equal(root.get("user").get("id"), sendRecord.getUser().getId());
////                    predicate= criteriaBuilder.and(predicate, equal);
////                }
////                return predicate;
                return criteriaBuilder.conjunction(); // 返回一个空的Predicate
            }
        };

        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<SendRecord> all = sendRecordDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有派出志愿者记录
     *
     * @return
     */
    public List<SendRecord> findAll() {
        return sendRecordDao.findAll();
    }

    public List<SendRecord> findByStatus(int status) {
        return sendRecordDao.findByStatus(status);
    }

    /**
     * 删除派出志愿者记录操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        sendRecordDao.deleteById(id);
    }


    /**
     * 查询所有派出志愿者记录个数
     *
     * @return
     */
    public long total() {
        return sendRecordDao.count();
    }


    /**
     * 完成状态
     * @param sendRecord
     * @return
     */
    @Transactional
    public boolean completeStatus(SendRecord sendRecord){
        try {
            sendRecordDao.updateStatus(sendRecord.getId(),SendRecord.STATUS_COMPLETE);
            User user = sendRecord.getUser();
            int integral = sendRecord.getIntegral();
            user.setIntegral(user.getIntegral()+integral);
            userDao.updateIntegral(user.getId(),user.getIntegral());
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
        return true;
    }


}
