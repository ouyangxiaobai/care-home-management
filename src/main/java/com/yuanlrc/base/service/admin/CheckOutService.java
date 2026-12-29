package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.*;
import com.yuanlrc.base.entity.admin.*;
import com.yuanlrc.base.util.StringUtil;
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
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/***
 * 退住业务逻辑层
 */
@Service
public class CheckOutService {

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
    private CheckOutDao checkOutDao;


    @Autowired
    private TransferRoomDao transferRoomDao;

    /**
     * 添加/编辑退住操作
     * 如果有id就是编辑 没有id就是添加
     */

    @Transactional
    public boolean save(CheckOut checkOut) {
        try {
            CheckIn checkIn = checkOut.getCheckIn();
            CostScheme costScheme = checkIn.getCostScheme();
            BigDecimal totalMoney = costScheme.getTotalMoney();
            Date startDate = checkIn.getStartDate();
            Date date = new Date();
            int days = StringUtil.daysBetween(startDate, date);
            int totalDays = 0;
            BigDecimal checkOutTotalMoney = BigDecimal.ZERO;
            BigDecimal dayc = BigDecimal.valueOf(days);
            BigDecimal checkInMoney = dayc.multiply(totalMoney);
            checkOutTotalMoney = checkOutTotalMoney.add(checkInMoney);
            String costDetails = "";
            costDetails += costScheme.getName() + ":" + costScheme.getDetail()+"==";
            totalDays += days;
            TransferRoom transferRoom = transferRoomDao.findByOldPeopleId(checkIn.getOldPeople().getId());
            if (transferRoom != null) {
                //说明有转房记录
                CostScheme costScheme1 = transferRoom.getCostScheme();
                BigDecimal totalMoney1 = costScheme1.getTotalMoney();
                Date newStartDate = transferRoom.getNewStartDate();
                int day = StringUtil.daysBetween(newStartDate, date);
                BigDecimal dayt = BigDecimal.valueOf(day);
                BigDecimal transferTotalMoney = dayt.multiply(totalMoney1);
                totalDays += day;
                checkOutTotalMoney = checkOutTotalMoney.add(transferTotalMoney);
                costDetails += costScheme1.getName() + ":" + costScheme1.getDetail();
            }
            checkOut.setCostSchemeDetail(costDetails);
            checkOut.setDays(totalDays);
            checkOut.setTotalMoney(checkOutTotalMoney);
            checkInDao.updateStatus(checkIn.getId(), CheckIn.CHECK_IN_OUT_STATUS);
            checkOutDao.save(checkOut);
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
        return true;
    }

    /**
     * 根据id查询退住
     *
     * @param id
     * @return
     */
    public CheckOut findById(Long id) {
        return checkOutDao.find(id);
    }

    /**
     * 分页查询退住列表
     *
     * @param checkOut
     * @param pageBean
     * @return
     */
    public PageBean<CheckOut> findList(CheckOut checkOut, PageBean<CheckOut> pageBean) {
        Specification<CheckOut> specification = new Specification<CheckOut>() {
            @Override
            public Predicate toPredicate(Root<CheckOut> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("oldPeople").get("name"), "%" + (checkOut.getOldPeople() == null ? "" : checkOut.getOldPeople().getName()) + "%");
                return predicate;
            }
        };
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<CheckOut> all = checkOutDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有退住
     *
     * @return
     */
    public List<CheckOut> findAll() {
        return checkOutDao.findAll();
    }


    public int updateStatus(Long id, int status) {
        return checkOutDao.updateStatus(id, status);
    }

    /**
     * 删除退住操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        checkOutDao.deleteById(id);
    }


    /**
     * 查询所有退住个数
     *
     * @return
     */
    public long total() {
        return checkOutDao.count();
    }


}
