package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 转房记录实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_transfer_room")
@EntityListeners(AuditingEntityListener.class)
public class TransferRoom extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@ManyToOne
	@JoinColumn(name = "old_people_id")
	private OldPeople oldPeople;//所属老人

	@ManyToOne
	@JoinColumn(name = "check_in")
	private CheckIn checkIn;//入住记录

	@Column(name = "new_start_date")
	private Date  newStartDate;//新的开始日期

	@Column(name = "new_end_date")
	private Date newEndDate;//新的结束日期

	@Column(name = "total_cost",length = 5)
	private BigDecimal totalCost;//总价

	@ManyToOne
	@JoinColumn(name = "building_id")
	private Building building;//所属楼栋

	@ManyToOne
	@JoinColumn(name = "room_id")
	private Room room;//所属房间

	@Column(name = "status",length = 5)
	private int status;//状态

	@ManyToOne
	@JoinColumn(name = "cost_scheme_id")
	private CostScheme costScheme;//费用方案


	@Column(name = "days",length = 5)
	private int days;//天数


	@Column(name = "remark",length = 255)
	private String remark;//备注

	@ManyToOne
	@JoinColumn(name = "nurse_work_id")
	private NurseWork nurseWork;//护工


	@ManyToOne
	@JoinColumn(name = "bead_house_id")
	private BeadHouse beadHouse;//所属养老院

	@ValidateEntity(required = true,errorRequiredMsg = "请选择日期")
	@Transient
	private String checkDate;//日期


	public BeadHouse getBeadHouse() {
		return beadHouse;
	}

	public void setBeadHouse(BeadHouse beadHouse) {
		this.beadHouse = beadHouse;
	}

	public CostScheme getCostScheme() {
		return costScheme;
	}

	public void setCostScheme(CostScheme costScheme) {
		this.costScheme = costScheme;
	}

	public OldPeople getOldPeople() {
		return oldPeople;
	}

	public void setOldPeople(OldPeople oldPeople) {
		this.oldPeople = oldPeople;
	}

	public CheckIn getCheckIn() {
		return checkIn;
	}

	public void setCheckIn(CheckIn checkIn) {
		this.checkIn = checkIn;
	}

	public Date getNewStartDate() {
		return newStartDate;
	}

	public void setNewStartDate(Date newStartDate) {
		this.newStartDate = newStartDate;
	}

	public Date getNewEndDate() {
		return newEndDate;
	}

	public void setNewEndDate(Date newEndDate) {
		this.newEndDate = newEndDate;
	}

	public BigDecimal getTotalCost() {
		return totalCost;
	}

	public void setTotalCost(BigDecimal totalCost) {
		this.totalCost = totalCost;
	}

	public Building getBuilding() {
		return building;
	}

	public void setBuilding(Building building) {
		this.building = building;
	}

	public Room getRoom() {
		return room;
	}

	public void setRoom(Room room) {
		this.room = room;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public NurseWork getNurseWork() {
		return nurseWork;
	}

	public void setNurseWork(NurseWork nurseWork) {
		this.nurseWork = nurseWork;
	}

	public String getCheckDate() {
		return checkDate;
	}

	public void setCheckDate(String checkDate) {
		this.checkDate = checkDate;
	}
}
