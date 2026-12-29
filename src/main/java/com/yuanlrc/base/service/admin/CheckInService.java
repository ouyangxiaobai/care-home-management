package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.*;
import com.yuanlrc.base.entity.admin.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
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
 * 入住业务逻辑层
 */
@Service
public class CheckInService {

    @Autowired
    private CheckInDao checkInDao;

    @Autowired
    private NurseWorkDao nurseWorkDao;

    @Autowired
    private RoomDao roomDao;

    @Autowired
    private CostSchemeDao costSchemeDao;

    @Autowired
    private OldPeopleDao oldPeopleDao;

    /**
     * 添加/编辑入住操作
     * 如果有id就是编辑 没有id就是添加
     */

    @Transactional
    public boolean save(CheckIn checkIn) {
        try {
            checkInDao.save(checkIn);
            Long roomId = checkIn.getRoom().getId();
            Room room = roomDao.find(roomId);
            int defaultNumber = room.getDefaultNumber();
            int i = defaultNumber - 1;
            if (i <= 0) {
                roomDao.updateStatus(roomId, Room.STATUS_OFF);
            } else {
                roomDao.updateDefaultNumber(roomId, i);
            }
            Long cid = checkIn.getCostScheme().getId();
            CostScheme costScheme = costSchemeDao.find(cid);
            costSchemeDao.updateSelectNumber(cid,costScheme.getSelectNumber()+1);
            oldPeopleDao.updateStatus(checkIn.getOldPeople().getId(), OldPeople.CHECK_IN_STATUS);
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
        return true;
    }

    /**
     * 根据id查询入住
     *
     * @param id
     * @return
     */
    public CheckIn findById(Long id) {
        return checkInDao.find(id);
    }

    /**
     * 分页查询入住列表
     *
     * @param checkIn
     * @param pageBean
     * @return
     */
    public PageBean<CheckIn> findList(CheckIn checkIn, PageBean<CheckIn> pageBean) {
        Specification<CheckIn> specification = new Specification<CheckIn>() {
            @Override
            public Predicate toPredicate(Root<CheckIn> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("oldPeople").get("name"), "%" + (checkIn.getOldPeople() == null?""  : checkIn.getOldPeople().getName()) + "%");
                return predicate;
            }
        };
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<CheckIn> all = checkInDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有入住
     *
     * @return
     */
    public List<CheckIn> findAll() {
        return checkInDao.findAll();
    }


    public int updateStatus(Long id,int status){
        return checkInDao.updateStatus(id,status);
    }
    /**
     * 删除入住操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        checkInDao.deleteById(id);
    }


    /**
     * 查询所有入住个数
     *
     * @return
     */
    public long total() {
        return checkInDao.count();
    }


}
