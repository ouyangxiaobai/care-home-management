package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.BeadHouseDao;
import com.yuanlrc.base.dao.admin.RedeemDao;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Redeem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * 积分兑换业务逻辑层
 */
@Service
public class RedeemService {

    @Autowired
    private RedeemDao redeemDao;

    /**
     * 添加/编辑积分兑换操作
     * 如果有id就是编辑 没有id就是添加
     */
    public Redeem save(Redeem redeem) {
        return redeemDao.save(redeem);
    }

    /**
     * 根据id查询积分兑换
     *
     * @param id
     * @return
     */
    public Redeem findById(Long id) {
        return redeemDao.find(id);
    }

    /**
     * 分页查询积分兑换列表
     *
     * @param redeem
     * @param pageBean
     * @return
     */
    public PageBean<Redeem> findList(Redeem redeem, PageBean<Redeem> pageBean) {
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 日志实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        matcher = matcher.withIgnorePaths("status", "integral", "number");
        Example<Redeem> example = Example.of(redeem, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(), sort);
        Page<Redeem> all = redeemDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有积分兑换
     *
     * @return
     */
    public List<Redeem> findAll() {
        return redeemDao.findAll();
    }

    public List<Redeem> findByStatus(int status) {
        return redeemDao.findByStatus(status);
    }

    /**
     * 删除积分兑换操作
     *
     * @param id
     */
    public void deleteById(Long id) {
        redeemDao.deleteById(id);
    }


    /**
     * 查询所有积分兑换个数
     *
     * @return
     */
    public long total() {
        return redeemDao.count();
    }

    /**
     * 根据名称查询积分兑换
     *
     * @param name
     * @return
     */
    public Redeem findByName(String name) {
        return redeemDao.findByName(name);
    }


}
