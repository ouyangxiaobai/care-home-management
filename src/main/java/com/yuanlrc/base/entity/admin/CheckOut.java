package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 退住实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_check_out")
@EntityListeners(AuditingEntityListener.class)
public class CheckOut extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int CHECK_OUT_STATUS_ON=0;
	public static final int CHECK_OUT_TRANSFER_STATUS=1;

	@ManyToOne
	@JoinColumn(name = "old_people_id")
	private OldPeople oldPeople;//所属老人

	@ManyToOne
	@JoinColumn(name = "check_in_id")
	private CheckIn checkIn;//入住记录


	@Column(name = "total_money",length = 6)
	private BigDecimal totalMoney;//总费用

	@Column(name = "days",length = 5)
	private int days;//天数


	@Column(name = "cost_scheme_detail",length = 255)
	private String costSchemeDetail;//费用详情


	@Column(name = "status",length = 5)
	private int status;//状态


	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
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

	public BigDecimal getTotalMoney() {
		return totalMoney;
	}

	public void setTotalMoney(BigDecimal totalMoney) {
		this.totalMoney = totalMoney;
	}

	public String getCostSchemeDetail() {
		return costSchemeDetail;
	}

	public void setCostSchemeDetail(String costSchemeDetail) {
		this.costSchemeDetail = costSchemeDetail;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
}
