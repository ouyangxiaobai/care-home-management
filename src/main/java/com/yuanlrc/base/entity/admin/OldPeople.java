package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;
import java.util.Date;

/**
 * 老年人实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_old_people")
@EntityListeners(AuditingEntityListener.class)
public class OldPeople extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int CHECK_IN_STATUS=1;//已入住

	public static final int NOT_CHECK_IN_STATUS=0;//未入住

	public static final int AGENT_STATUS=2;//代理

	@ValidateEntity(required = true,errorRequiredMsg = "请填写姓名")
	@Column(name = "name",length = 32)
	private String name;//姓名

	@Column(name = "age",length = 5)
	private int age;//年龄

	@Column(name = "no",length = 128)
	private String no;//编号

	@ValidateEntity(required = true,errorRequiredMsg = "请填写联系方式")
	@Column(name = "mobile",length = 32)
	private String mobile;//联系方式

	@ValidateEntity(required = true,errorRequiredMsg = "请填写籍贯")
	@Column(name = "native_place",length = 12)
	private String nativePlace;//籍贯

	@ValidateEntity(required = true,errorRequiredMsg = "请填写身份证号")
	@Column(name = "card_id",length = 64)
	private String  cardId;//身份证号

	@Column(name = "status",length = 5)
	private int status;//状态

	@Column(name = "health_status",length = 5)
	private int healthStatus;//健康状态

	@ValidateEntity(required = true,errorRequiredMsg = "请填写爱好")
	@Column(name = "hobby",length = 255)
	private String hobby;//爱好

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "birthday",length = 5)
	private Date birthday;//生日

	@Column(name = "gender",length = 5)
	private int gender;//性别

	@Column(name = "info",length = 255)
	private String info;//简介

	@ValidateEntity(required = true,errorRequiredMsg = "请填写居住地")
	@Column(name = "address",length = 255)
	private String address;//居住地


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getNo() {
		return no;
	}

	public void setNo(String no) {
		this.no = no;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getNativePlace() {
		return nativePlace;
	}

	public void setNativePlace(String nativePlace) {
		this.nativePlace = nativePlace;
	}

	public String getCardId() {
		return cardId;
	}

	public void setCardId(String cardId) {
		this.cardId = cardId;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getHealthStatus() {
		return healthStatus;
	}

	public void setHealthStatus(int healthStatus) {
		this.healthStatus = healthStatus;
	}

	public String getHobby() {
		return hobby;
	}

	public void setHobby(String hobby) {
		this.hobby = hobby;
	}

	public Date getBirthday() {
		return birthday;
	}

	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}

	public int getGender() {
		return gender;
	}

	public void setGender(int gender) {
		this.gender = gender;
	}

	public String getInfo() {
		return info;
	}

	public void setInfo(String info) {
		this.info = info;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "OldPeople{" +
				"name='" + name + '\'' +
				", age=" + age +
				", no='" + no + '\'' +
				", mobile='" + mobile + '\'' +
				", nativePlace='" + nativePlace + '\'' +
				", cardId='" + cardId + '\'' +
				", status=" + status +
				", healthStatus=" + healthStatus +
				", hobby='" + hobby + '\'' +
				", birthday=" + birthday +
				", gender=" + gender +
				", info='" + info + '\'' +
				", address='" + address + '\'' +
				'}';
	}
}
