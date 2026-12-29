package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.BeadHouseDao;
import com.yuanlrc.base.dao.admin.CostSchemeDao;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.CostScheme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * 费用方案业务逻辑层
 */
@Service
public class CostSchemeService {

    @Autowired
    private CostSchemeDao costSchemeDao;

    /**
     * 添加/编辑费用方案操作
     * 如果有id就是编辑 没有id就是添加
     */
    public CostScheme save(CostScheme costScheme){
        return costSchemeDao.save(costScheme);
    }

    /**
     * 根据id查询费用方案
     * @param id
     * @return
     */
    public CostScheme findById(Long id){
        return costSchemeDao.find(id);
    }
    /**
     * 分页查询费用方案列表
     * @param costScheme
     * @param pageBean
     * @return
     */
    public PageBean<CostScheme> findList(CostScheme costScheme, PageBean<CostScheme> pageBean){
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 日志实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        matcher = matcher.withIgnorePaths("status","totalMoney","selectNumber");
        Example<CostScheme> example = Example.of(costScheme, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<CostScheme> all = costSchemeDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有费用方案
     * @return
     */
    public List<CostScheme> findAll(){
        return costSchemeDao.findAll();
    }

    public List<CostScheme> findByStatus(int status){
        return costSchemeDao.findByStatus(status);
    }

    /**
     * 删除费用方案操作
     * @param id
     */
    public void deleteById(Long id){
        costSchemeDao.deleteById(id);
    }


    /**
     * 查询所有费用方案个数
     * @return
     */
    public long total(){
        return costSchemeDao.count();
    }

    /**
     * 根据名称查询费用方案
     * @param name
     * @return
     */
    public CostScheme findByName(String name){
        return costSchemeDao.findByName(name);
    }


}
