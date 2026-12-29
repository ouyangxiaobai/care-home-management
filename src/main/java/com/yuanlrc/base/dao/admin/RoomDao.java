package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Building;
import com.yuanlrc.base.entity.admin.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 房间Dao层
 */
@Repository
public interface RoomDao extends JpaRepository<Room,Long> {

    /**
     * 根据id查询房间 编辑的时候会用
     * @param id
     * @return
     */
    @Query("select r from Room r where r.id=:id")
    public Room find(@Param("id") Long id);


    /**
     * 根据房间号查询房间
     * @param roomNumber
     * @return
     */
    public Room findByRoomNumber(@Param("roomNumber") String roomNumber);


    /**
     * 根据房间号和所属楼栋查询房间
     * @param roomNumber
     * @param buildingId
     * @return
     */
    public Room findByRoomNumberAndBuildingId(@Param("roomNumber")String roomNumber,@Param("buildingId")Long buildingId);


    /**
     * 根据楼房id和状态查询房间
     * @param bid
     * @param status
     * @return
     */
    public List<Room> findByBuildingIdAndStatus(@Param("bid")Long bid,@Param("status")int status);

    /**
     * 根据id更新状态
     * @param id
     * @param status
     * @return
     */
    @Modifying
    @Transactional
    @Query(value = "update ylrc_room set status=:status where id=:id",nativeQuery = true)
    public int updateStatus(@Param("id")Long id,@Param("status")int status);

    /**
     * 根据id更新床位剩余数量
     * @param id
     * @return
     */
    @Modifying
    @Transactional
    @Query(value = "update ylrc_room set default_number=:defaultNumber where id=:id",nativeQuery = true)
    public int updateDefaultNumber(@Param("id")Long id,@Param("defaultNumber")int defaultNumber);
}
