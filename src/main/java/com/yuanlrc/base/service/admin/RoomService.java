package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.BuildingDao;
import com.yuanlrc.base.dao.admin.RoomDao;
import com.yuanlrc.base.entity.admin.Building;
import com.yuanlrc.base.entity.admin.Room;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

/***
 * 房间业务逻辑层
 */
@Service
public class RoomService {

    @Autowired
    private RoomDao roomDao;

    /**
     * 添加/编辑房间操作
     * 如果有id就是编辑 没有id就是添加
     */
    public Room save(Room room){
        return roomDao.save(room);
    }

    /**
     * 根据id查询房间
     * @param id
     * @return
     */
    public Room findById(Long id){
        return roomDao.find(id);
    }
    /**
     * 分页查询房间列表
     * @param room
     * @param pageBean
     * @return
     */
    public PageBean<Room> findList(Room room, PageBean<Room> pageBean){
        //第一步 创建构造器 ExampleMatcher  withMatcher这里指的就是 要查询的条件
        //name 日志实体类中的 name contains包含的意思 可以理解为 like
        ExampleMatcher matcher = ExampleMatcher.matching().withMatcher("roomNumber", ExampleMatcher.GenericPropertyMatchers.contains());
        matcher = matcher.withIgnorePaths("floor", "bedNumber","defaultNumber","status");
        Example<Room> example = Example.of(room, matcher);
        //第二步 创建分页 PageRequest.of
        //第三步 sort 排序
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        PageRequest pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<Room> all = roomDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }


    /**
     * 查询所有房间
     * @return
     */
    public List<Room> findAll(){
        return roomDao.findAll();
    }

    /**
     * 删除房间操作
     * @param id
     */
    public void deleteById(Long id){
        roomDao.deleteById(id);
    }


    /**
     * 查询所有房间个数
     * @return
     */
    public long total(){
        return roomDao.count();
    }

    /**
     * 根据房间号查询房间
     * @param roomNumber
     * @return
     */
    public Room findByRoomNumber(String roomNumber){
        return roomDao.findByRoomNumber(roomNumber);
    }

    /**
     * 根据房间号和所属楼栋查询房间
     * @param roomNumber
     * @param buildingId
     * @return
     */
    public Room findByRoomNumberAndBuildingId(String roomNumber,Long buildingId){
        return roomDao.findByRoomNumberAndBuildingId(roomNumber,buildingId);
    }

    /**
     * 根据楼房id和状态查询房间
     * @param bid
     * @param status
     * @return
     */
    public List<Room> findByBuildingIdAndStatus(Long bid,int status){
        return roomDao.findByBuildingIdAndStatus(bid,status);
    }


    /**
     * 根据id更新状态
     * @param id
     * @param status
     * @return
     */
    public int updateStatus(Long id,int status){
        return roomDao.updateStatus(id,status);
    }

    /**
     * 根据id更新床位剩余数量
     * @param id
     * @return
     */
    public int updateDefaultNumber(Long id,int defaultNumber){
        return roomDao.updateDefaultNumber(id,defaultNumber);
    }

}
