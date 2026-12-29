package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

/**
 * 医生派出记录实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_doctor_send_record")
@EntityListeners(AuditingEntityListener.class)
public class DoctorSendRecord extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int STATUS_NOT_COMPLETE=0;

	public static final int STATUS_COMPLETE=1;

	@ManyToOne
	@JoinColumn(name = "old_people_id")
	private OldPeople oldPeople;//所属老人

	@ManyToOne
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;//所属医生

	@ValidateEntity(required = true,errorRequiredMsg = "请选择派出时间")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "send_Date")
	private Date sendDate;//派出时间

	@ValidateEntity(required = true,errorRequiredMsg = "请填写派出理由")
	@Column(name = "reason",length = 25)
	private String reason;//理由

	@Column(name = "status",length = 5)
	private int status;//状态

	public OldPeople getOldPeople() {
		return oldPeople;
	}

	public void setOldPeople(OldPeople oldPeople) {
		this.oldPeople = oldPeople;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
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
