package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 医生实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_doctor")
@EntityListeners(AuditingEntityListener.class)
public class Doctor extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int ATTENDANCE_STATUS=0;//出勤

	public static final int VACATION_STATUS=1;//休假

	@Column(name = "dno",length = 64)
	private String dno;//编号

	@ValidateEntity(required = true,errorRequiredMsg = "请填写医生名称")
	@Column(name = "name",length = 64)
	private String name;//医生名称

	@ValidateEntity(required = true,errorRequiredMsg = "请填写手机号")
	@Column(name = "mobile",length = 64)
	private String mobile;//手机号

	@Column(name = "gender",length = 5)
	private int gender;//性别

	@Column(name = "age",length = 5)
	private int age;//年龄

	@Column(name = "education",length = 5)
	private int education;//教育

	@ValidateEntity(required = true,errorRequiredMsg = "请填写科室")
	@Column(name = "department",length = 16)
	private String department;//科室

	@Column(name ="remark",length = 255)
	private String remark;//备注

	@Column(name = "status",length = 5)
	private int status;//状态

	@ValidateEntity(required = true,errorRequiredMsg = "请填写邮箱")
	@Column(name = "email",length = 64)
	private String email;//邮箱



	public String getDno() {
		return dno;
	}

	public void setDno(String dno) {
		this.dno = dno;
	}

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

	public int getEducation() {
		return education;
	}

	public void setEducation(int education) {
		this.education = education;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
