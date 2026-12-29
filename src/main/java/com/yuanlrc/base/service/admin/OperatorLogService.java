package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.OperatorLogDao;
import com.yuanlrc.base.dao.admin.OperatorLogDao;
import com.yuanlrc.base.entity.admin.OperatorLog;
import com.yuanlrc.base.entity.admin.OperatorLog;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.util.IpUtil;
import com.yuanlrc.base.util.SessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.net.UnknownHostException;
import java.util.List;

/***
 * 日志业务逻辑层
 */
@Service
public class OperatorLogService {

    @Autowired
    private OperatorLogDao operatorLogDao;

    /**
     * 添加/编辑日志操作
     * 如果有id就是编辑 没有id就是添加
     */
    public OperatorLog save(OperatorLog operatorLog){
        return operatorLogDao.save(operatorLog);
    }


    /**
     * 删除日志操作
     * @param id
     */
    public void deleteById(Long id){
        operatorLogDao.deleteById(id);
    }

    /**
     * 删除所有日志
     */
    public void deleteAll(){
        operatorLogDao.deleteAll();
    }

    /**
     * 分页查询日志列表
     * @param operatorLog
     * @param pageBean
     * @return
     */
    public PageBean<OperatorLog> findList(OperatorLog operatorLog,PageBean<OperatorLog> pageBean){
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 日志实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("operatorNamer", ExampleMatcher.GenericPropertyMatchers.contains());
        Example<OperatorLog> example = Example.of(operatorLog, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<OperatorLog> all = operatorLogDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }

    /**
     * 查询所有日志
     * @return
     */
    public List<OperatorLog> findAll(){
        return operatorLogDao.findAll();
    }

    /**
     * 根据日志id查询日志
     * @param id
     * @return
     */
    public OperatorLog findById(Long id){
        return operatorLogDao.find(id);
    }


    /**
     * 添加日志操作
     * @param content
     * @return
     */
    public OperatorLog add(String content) {
        OperatorLog operatorLog = new OperatorLog();
        try {
            User loginedUser = SessionUtil.getLoginedUser();
            String name=loginedUser==null?"未知用户":loginedUser.getName();
            operatorLog.setOperatorNamer(name);
            operatorLog.setContent(content);
            operatorLog.setIp(IpUtil.getIp());
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        OperatorLog save = operatorLogDao.save(operatorLog);
        return save;
    }

    /**
     * 查询所有的日志个数
     * @return
     */
    public long total(){
        return operatorLogDao.count();
    }

}
