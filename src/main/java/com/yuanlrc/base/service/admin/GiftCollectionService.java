package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.GiftCollectionDao;
import com.yuanlrc.base.dao.admin.RedeemDao;
import com.yuanlrc.base.dao.admin.UserDao;
import com.yuanlrc.base.entity.admin.GiftCollection;
import com.yuanlrc.base.entity.admin.Redeem;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.util.SessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.List;

/***
 * 积分兑换记录业务逻辑层
 */
@Service
public class GiftCollectionService {

    @Autowired
    private GiftCollectionDao giftCollectionDao;

    @Autowired
    private UserDao userDao;

    @Autowired
    private RedeemDao redeemDao;

    /**
     * 添加/编辑积分兑换记录操作
     * 如果有id就是编辑 没有id就是添加
     */
    @Transactional
    public boolean save(GiftCollection giftCollection){
        try {
            User user = giftCollection.getUser();
            int userIntegral = user.getIntegral();
            int integral = giftCollection.getIntegral();
            int i = userIntegral - integral;
            userDao.updateIntegral(user.getId(),i);
            Redeem redeem = giftCollection.getRedeem();
            int defaultNumber = redeem.getNumber() - 1;
            if(defaultNumber<=0){
                redeem.setNumber(0);
                redeem.setStatus(Redeem.USER_STATUS_OFF);
            }else{
                redeem.setNumber(defaultNumber);
            }
            redeemDao.save(redeem);
            giftCollectionDao.save(giftCollection);
        }catch (Exception e){
            return false;
        }
        return true;
    }

    /**
     * 根据id查询积分兑换记录
     * @param id
     * @return
     */
    public GiftCollection findById(Long id){
        return giftCollectionDao.find(id);
    }
    /**
     * 分页查询积分兑换记录列表
     * @param giftCollection
     * @param pageBean
     * @return
     */
    public PageBean<GiftCollection> findList(GiftCollection giftCollection, PageBean<GiftCollection> pageBean){

        Specification<GiftCollection> specification = new Specification<GiftCollection>() {
            @Override
            public Predicate toPredicate(Root<GiftCollection> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.like(root.get("user").get("name"), "%" + (giftCollection.getUser() == null ? "" : giftCollection.getUser().getName()) + "%");
                User loginedUser = SessionUtil.getLoginedUser();

                if(loginedUser.getRole().getId()==3L){
                    Predicate equal = criteriaBuilder.equal(root.get("user").get("id"), loginedUser.getId());
                    predicate= criteriaBuilder.and(predicate, equal);
                }
                return predicate;
            }
        };


        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<GiftCollection> all = giftCollectionDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有积分兑换记录
     * @return
     */
    public List<GiftCollection> findAll(){
        return giftCollectionDao.findAll();
    }

    /**
     * 删除积分兑换记录操作
     * @param id
     */
    public void deleteById(Long id){
        giftCollectionDao.deleteById(id);
    }


    /**
     * 查询所有积分兑换记录个数
     * @return
     */
    public long total(){
        return giftCollectionDao.count();
    }

}
