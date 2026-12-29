package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 来访记录实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_visit")
@EntityListeners(AuditingEntityListener.class)
public class Visit extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@ValidateEntity(required = true,errorRequiredMsg = "请填写姓名")
	@Column(name = "name",length = 64)
	private String name;//姓名

	@ValidateEntity(required = true,errorRequiredMsg = "请填写手机号")
	@Column(name ="mobile",length = 64)
	private String mobile;//手机号

	@Column(name = "gender",length = 5)
	private int gender;//性别

	@Column(name = "age",length = 5)
	private int age;//年龄

	@ManyToOne
	@JoinColumn(name = "old_people_id")
	private OldPeople oldPeople;//来访老人

	@Column(name = "personal_number",length = 5)
	private int personalNumber;//来访人数

	@ValidateEntity(required = true,errorRequiredMsg = "请填写来访日期")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "visit_date",length = 64)
	private Date visitDate;//来访日期

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "leave_date",length = 64)
	private Date leaveDate;//离开日期

	@Column(name = "status",length = 5)
	private int status;//状态

	@ValidateEntity(required = true,errorRequiredMsg = "请填写探访事由")
	@Column(name = "remark",length = 255)
	private String remark;//事由

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public int getGender() {
		return gender;
	}

	public void setGender(int gender) {
		this.gender = gender;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public OldPeople getOldPeople() {
		return oldPeople;
	}

	public void setOldPeople(OldPeople oldPeople) {
		this.oldPeople = oldPeople;
	}

	public int getPersonalNumber() {
		return personalNumber;
	}

	public void setPersonalNumber(int personalNumber) {
		this.personalNumber = personalNumber;
	}

	public Date getVisitDate() {
		return visitDate;
	}

	public void setVisitDate(Date visitDate) {
		this.visitDate = visitDate;
	}

	public Date getLeaveDate() {
		return leaveDate;
	}

	public void setLeaveDate(Date leaveDate) {
		this.leaveDate = leaveDate;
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

	@Override
	public String toString() {
		return "Visit{" +
				"name='" + name + '\'' +
				", mobile='" + mobile + '\'' +
				", gender=" + gender +
				", age=" + age +
				", oldPeople=" + oldPeople +
				", personalNumber=" + personalNumber +
				", visitDate=" + visitDate +
				", leaveDate=" + leaveDate +
				", remark='" + remark + '\'' +
				'}';
	}
}
