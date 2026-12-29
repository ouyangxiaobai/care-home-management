package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 入住实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_check_in")
@EntityListeners(AuditingEntityListener.class)
public class CheckIn extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int CHECK_IN_STATUS_ON=0;
	public static final int CHECK_IN_TRANSFER_STATUS=1;
	public static final int CHECK_IN_OUT_STATUS=2;

	@ManyToOne
	@JoinColumn(name = "old_people_id")
	private OldPeople oldPeople;//所属老人

	@ManyToOne
	@JoinColumn(name = "bead_house_id")
	private BeadHouse beadHouse;//所属养老院

	@ManyToOne
	@JoinColumn(name = "cost_scheme_id")
	private CostScheme costScheme;//所属方案

	@ManyToOne
	@JoinColumn(name = "building_id")
	private Building building;//所属楼房

	@ManyToOne
	@JoinColumn(name = "room_id")
	private Room room;//所属房间

	@Column(name = "days",length = 5)
	private int days;//天数

	@Column(name = "total_cost",length = 5)
	private BigDecimal totalCost;//总费用

	@Column(name = "status",length = 5)
	private int status;//状态

	@Column(name = "remark",length = 255)
	private String remark;//备注

	@ManyToOne
	@JoinColumn(name = "nurse_work_id")
	private NurseWork nurseWork;//护工


	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "start_date")
	private Date startDate; //开始日期时间

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "end_date")//结束日期时间
	private Date endDate;

	@ValidateEntity(required = true,errorRequiredMsg = "请选择日期")
	@Transient
	private String checkDate;//日期

	public String getCheckDate() {
		return checkDate;
	}

	public void setCheckDate(String checkDate) {
		this.checkDate = checkDate;
	}

	public BeadHouse getBeadHouse() {
		return beadHouse;
	}

	public void setBeadHouse(BeadHouse beadHouse) {
		this.beadHouse = beadHouse;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public NurseWork getNurseWork() {
		return nurseWork;
	}

	public void setNurseWork(NurseWork nurseWork) {
		this.nurseWork = nurseWork;
	}

	public OldPeople getOldPeople() {
		return oldPeople;
	}

	public void setOldPeople(OldPeople oldPeople) {
		this.oldPeople = oldPeople;
	}

	public CostScheme getCostScheme() {
		return costScheme;
	}

	public void setCostScheme(CostScheme costScheme) {
		this.costScheme = costScheme;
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

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public BigDecimal getTotalCost() {
		return totalCost;
	}

	public void setTotalCost(BigDecimal totalCost) {
		this.totalCost = totalCost;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
}
