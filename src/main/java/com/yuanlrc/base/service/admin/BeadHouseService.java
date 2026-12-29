package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.BeadHouseDao;
import com.yuanlrc.base.dao.admin.BeadHouseDao;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.BeadHouse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * 养老院业务逻辑层
 */
@Service
public class BeadHouseService {

    @Autowired
    private BeadHouseDao beadHouseDao;

    /**
     * 添加/编辑养老院操作
     * 如果有id就是编辑 没有id就是添加
     */
    public BeadHouse save(BeadHouse beadHouse){
        return beadHouseDao.save(beadHouse);
    }

    /**
     * 根据id查询养老院
     * @param id
     * @return
     */
    public BeadHouse findById(Long id){
        return beadHouseDao.find(id);
    }
    /**
     * 分页查询养老院列表
     * @param beadHouse
     * @param pageBean
     * @return
     */
    public PageBean<BeadHouse> findList(BeadHouse beadHouse, PageBean<BeadHouse> pageBean){
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 日志实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("title", ExampleMatcher.GenericPropertyMatchers.contains());
        matcher = matcher.withIgnorePaths("status", "type","personalNum");
        Example<BeadHouse> example = Example.of(beadHouse, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<BeadHouse> all = beadHouseDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有养老院
     * @return
     */
    public List<BeadHouse> findAll(){
        return beadHouseDao.findAll();
    }

    public List<BeadHouse> findByStatus(int status){
        return beadHouseDao.findByStatus(status);
    }

    /**
     * 删除养老院操作
     * @param id
     */
    public void deleteById(Long id){
        beadHouseDao.deleteById(id);
    }


    /**
     * 查询所有养老院个数
     * @return
     */
    public long total(){
        return beadHouseDao.count();
    }

    /**
     * 根据标题查询养老院
     * @param title
     * @return
     */
    public BeadHouse findByTitle(String title){
        return beadHouseDao.findByTitle(title);
    }


}
