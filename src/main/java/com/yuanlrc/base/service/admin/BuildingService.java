package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.BeadHouseDao;
import com.yuanlrc.base.dao.admin.BuildingDao;
import com.yuanlrc.base.entity.admin.BeadHouse;
import com.yuanlrc.base.entity.admin.Building;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * 楼栋业务逻辑层
 */
@Service
public class BuildingService {

    @Autowired
    private BuildingDao buildingDao;

    /**
     * 添加/编辑楼栋操作
     * 如果有id就是编辑 没有id就是添加
     */
    public Building save(Building building){
        return buildingDao.save(building);
    }

    /**
     * 根据id查询楼栋
     * @param id
     * @return
     */
    public Building findById(Long id){
        return buildingDao.find(id);
    }
    /**
     * 分页查询楼栋列表
     * @param building
     * @param pageBean
     * @return
     */
    public PageBean<Building> findList(Building building, PageBean<Building> pageBean){
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 日志实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        matcher = matcher.withIgnorePaths("roomNumber", "buildNumber");
        Example<Building> example = Example.of(building, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<Building> all = buildingDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有楼栋
     * @return
     */
    public List<Building> findAll(){
        return buildingDao.findAll();
    }

    /**
     * 删除楼栋操作
     * @param id
     */
    public void deleteById(Long id){
        buildingDao.deleteById(id);
    }


    /**
     * 查询所有楼栋个数
     * @return
     */
    public long total(){
        return buildingDao.count();
    }

    /**
     * 根据名称查询楼栋
     * @param name
     * @return
     */
    public Building findByName(String name){
        return buildingDao.findByName(name);
    }

    /**
     * 根据养老院id查询楼栋
     * @param hid
     * @return
     */
    public List<Building> findByBeadHouseId(Long hid){
        return buildingDao.findByBeadHouseId(hid);
    }

}
