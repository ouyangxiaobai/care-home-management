package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 外出实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_go_out")
@EntityListeners(AuditingEntityListener.class)
public class GoOut extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@ManyToOne
	@JoinColumn(name = "old_people_id")
	private OldPeople oldPeople;//所属老人

	@ValidateEntity(required = true,errorRequiredMsg = "请填写开始日期")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "start_date")
	private Date startDate;//开始日期

	@ValidateEntity(required = true,errorRequiredMsg = "请填写结束日期")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "end_date")
	private Date endDate;//结束日期

	@ManyToOne
	@JoinColumn(name = "relatives_id")
	private Relatives relatives;//所属亲属

	@ValidateEntity(required = true,errorRequiredMsg = "请填写原因")
	@Column(name = "cause",length = 64)
	private String cause;//原因

	@Column(name = "status",length = 5)
	private int status;//状态

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public OldPeople getOldPeople() {
		return oldPeople;
	}

	public void setOldPeople(OldPeople oldPeople) {
		this.oldPeople = oldPeople;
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

	public Relatives getRelatives() {
		return relatives;
	}

	public void setRelatives(Relatives relatives) {
		this.relatives = relatives;
	}

	public String getCause() {
		return cause;
	}

	public void setCause(String cause) {
		this.cause = cause;
	}
}
