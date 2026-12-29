package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 房间实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_room")
@EntityListeners(AuditingEntityListener.class)
public class Room extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int STATUS_ON=0;
	public static final int STATUS_OFF=1;

	@ValidateEntity(required = true,errorRequiredMsg = "请填写房间号")
	@Column(name = "room_number",length = 64)
	private String roomNumber;//房间号

	@ManyToOne
	@JoinColumn(name = "building_id")
	private Building building;//所属楼栋

	@Column(name = "floor",length = 64)
	private int floor;//楼层

	@Column(name = "bed_number",length = 5)
	private int bedNumber;//床位数量

	@Column(name = "default_number",length = 5)
	private int defaultNumber;//剩余床位数量

	@Column(name = "remark",length = 255)
	private String remark;//备注

	@Column(name = "status",length = 5)
	private int status;//状态

	public String getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public Building getBuilding() {
		return building;
	}

	public void setBuilding(Building building) {
		this.building = building;
	}

	public int getFloor() {
		return floor;
	}

	public void setFloor(int floor) {
		this.floor = floor;
	}

	public int getBedNumber() {
		return bedNumber;
	}

	public void setBedNumber(int bedNumber) {
		this.bedNumber = bedNumber;
	}

	public int getDefaultNumber() {
		return defaultNumber;
	}

	public void setDefaultNumber(int defaultNumber) {
		this.defaultNumber = defaultNumber;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
}
