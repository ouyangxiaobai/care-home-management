package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.BeadHouseDao;
import com.yuanlrc.base.dao.admin.NurseWorkDao;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.NurseWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * 护工业务逻辑层
 */
@Service
public class NurseWorkService {

    @Autowired
    private NurseWorkDao nurseWorkDao;

    /**
     * 添加/编辑护工操作
     * 如果有id就是编辑 没有id就是添加
     */
    public NurseWork save(NurseWork nurseWork){
        return nurseWorkDao.save(nurseWork);
    }

    /**
     * 根据id查询护工
     * @param id
     * @return
     */
    public NurseWork findById(Long id){
        return nurseWorkDao.find(id);
    }
    /**
     * 分页查询护工列表
     * @param nurseWork
     * @param pageBean
     * @return
     */
    public PageBean<NurseWork> findList(NurseWork nurseWork, PageBean<NurseWork> pageBean){
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 日志实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        matcher = matcher.withIgnorePaths("status", "gender","age","type","price","education");
        Example<NurseWork> example = Example.of(nurseWork, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<NurseWork> all = nurseWorkDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有护工
     * @return
     */
    public List<NurseWork> findAll(){
        return nurseWorkDao.findAll();
    }

    public List<NurseWork> findByStatus(int status){
        return nurseWorkDao.findByStatus(status);
    }

    /**
     * 删除护工操作
     * @param id
     */
    public void deleteById(Long id){
        nurseWorkDao.deleteById(id);
    }


    /**
     * 查询所有护工个数
     * @return
     */
    public long total(){
        return nurseWorkDao.count();
    }

    /**
     * 根据标题查询护工
     * @param name
     * @return
     */
    public NurseWork findByName(String name){
        return nurseWorkDao.findByName(name);
    }


}
