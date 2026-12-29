package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

/**
 * 志愿者派出实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_send_record")
@EntityListeners(AuditingEntityListener.class)
public class SendRecord extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int STATUS_NOT_COMPLETE=0;

	public static final int STATUS_COMPLETE=1;

	@ManyToOne
	@JoinColumn(name = "old_people_id")
	private OldPeople oldPeople;//所属老人

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;//所属志愿者

	@ValidateEntity(required = true,errorRequiredMsg = "请选择派出时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "send_Date")
	private Date sendDate;//派出时间

	@ValidateEntity(required = true,errorRequiredMsg = "请填写派出理由")
	@Column(name = "reason",length = 25)
	private String reason;//理由

	@Column(name = "integral",length = 5)
	private int integral;//派出积分

	@Column(name = "complete_date",length = 10)
	private Date completeDate;//完成日期

	@Column(name = "status",length = 5)
	private int status;//状态

	public Date getCompleteDate() {
		return completeDate;
	}

	public void setCompleteDate(Date completeDate) {
		this.completeDate = completeDate;
	}

	public int getIntegral() {
		return integral;
	}

	public void setIntegral(int integral) {
		this.integral = integral;
	}

	public OldPeople getOldPeople() {
		return oldPeople;
	}

	public void setOldPeople(OldPeople oldPeople) {
		this.oldPeople = oldPeople;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Date getSendDate() {
		return sendDate;
	}

	public void setSendDate(Date sendDate) {
		this.sendDate = sendDate;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
}
