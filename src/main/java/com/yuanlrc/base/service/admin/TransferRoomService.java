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
 * 转房记录业务逻辑层
 */
@Service
public class TransferRoomService {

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

    @Autowired
    private TransferRoomDao transferRoomDao;

    /**
     * 添加/编辑转房记录操作
     * 如果有id就是编辑 没有id就是添加
     */

    @Transactional
    public boolean save(TransferRoom transferRoom) {
        CheckIn checkIn = transferRoom.getCheckIn();
        Room room = checkIn.getRoom();
        CostScheme costScheme = checkIn.getCostScheme();
        try {
            roomDao.updateDefaultNumber(room.getId(), room.getDefaultNumber() + 1);
            roomDao.updateStatus(room.getId(), Room.STATUS_ON);
            costSchemeDao.updateSelectNumber(costScheme.getId(), costScheme.getSelectNumber() + 1);
            transferRoomDao.save(transferRoom);
            checkInDao.updateStatus(checkIn.getId(),CheckIn.CHECK_IN_TRANSFER_STATUS);
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
        return true;
    }


    /**
     * 根据id查询转房记录
     *
     * @param id
     * @return
     */
    public TransferRoom findById(Long id) {
        return transferRoomDao.find(id);
    }

    /**
     * 分页查询转房记录列表
     *
     * @param transferRoom
     * @param pageBean
     * @return
     */
    public PageBean<TransferRoom> findList(TransferRoom transferRoom, PageBean<TransferRoom> pageBean) {
        Specification<TransferRoom> specification = new Specification<TransferRoom>() {
            @Override
            public Predicate toPredicate(Root<TransferRoom> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("oldPeople").get("name"), "%" + (transferRoom.getOldPeople() == null ? "" : transferRoom.getOldPeople().getName()) + "%");
                return predicate;
            }
        };
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<TransferRoom> all = transferRoomDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有转房记录
     *
     * @return
     */
    public List<TransferRoom> findAll() {
        return transferRoomDao.findAll();
    }

    /**
     * 删除转房记录操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        transferRoomDao.deleteById(id);
    }


    /**
     * 查询所有转房记录个数
     *
     * @return
     */
    public long total() {
        return transferRoomDao.count();
    }


}
