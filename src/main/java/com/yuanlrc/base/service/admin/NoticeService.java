package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.NoticeDao;
import com.yuanlrc.base.dao.admin.NoticeDao;
import com.yuanlrc.base.entity.admin.Notice;
import com.yuanlrc.base.entity.admin.Notice;
import com.yuanlrc.base.entity.admin.OperatorLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * 公告业务逻辑层
 */
@Service
public class NoticeService {

    @Autowired
    private NoticeDao noticeDao;

    /**
     * 添加/编辑公告操作
     * 如果有id就是编辑 没有id就是添加
     */
    public Notice save(Notice notice){
        return noticeDao.save(notice);
    }

    /**
     * 根据id查询公告
     * @param id
     * @return
     */
    public Notice findById(Long id){
        return noticeDao.find(id);
    }
    /**
     * 分页查询公告列表
     * @param notice
     * @param pageBean
     * @return
     */
    public PageBean<Notice> findList(Notice notice, PageBean<Notice> pageBean){
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 日志实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("title", ExampleMatcher.GenericPropertyMatchers.contains());
        matcher = matcher.withIgnorePaths("status", "sort","type");
        Example<Notice> example = Example.of(notice, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<Notice> all = noticeDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有公告
     * @return
     */
    public List<Notice> findAll(){
        return noticeDao.findAll();
    }

    /**
     * 删除公告操作
     * @param id
     */
    public void deleteById(Long id){
        noticeDao.deleteById(id);
    }


    /**
     * 查询所有公告个数
     * @return
     */
    public long total(){
        return noticeDao.count();
    }
}
