package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 楼房实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_building")
@EntityListeners(AuditingEntityListener.class)
public class Building extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@ValidateEntity(required = true,errorRequiredMsg = "请填写名称")
	@Column(name = "name",length = 64)
	private String name;//名称

	@ValidateEntity(required = true,errorRequiredMsg = "请填写地址")
	@Column(name = "address",length = 64)
	private String address;//地址

	@Column(name = "room_number")
	private int roomNumber;//房间数

	@Column(name = "build_number")
	private int buildNumber;//楼层数

	@Column(name = "remark",length = 255)
	private String remark;//备注

	@ManyToOne
	@JoinColumn(name = "bead_house_id")
	private BeadHouse beadHouse;//所属养老院

	public BeadHouse getBeadHouse() {
		return beadHouse;
	}

	public void setBeadHouse(BeadHouse beadHouse) {
		this.beadHouse = beadHouse;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public int getBuildNumber() {
		return buildNumber;
	}

	public void setBuildNumber(int buildNumber) {
		this.buildNumber = buildNumber;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
}
