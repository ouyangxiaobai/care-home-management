package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * 护工实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_nurse_work")
@EntityListeners(AuditingEntityListener.class)
public class NurseWork extends BaseEntity {


	private static final long serialVersionUID = 1L;

	public static final int NURSE_WORK_NORMAL=0;//正常

	public static final int NURSE_WORK_RESIGN=1;//辞职

	@Column(name = "no",length = 64)
	private String no;//编号

	@ValidateEntity(required = true,errorRequiredMsg = "请填写姓名")
	@Column(name = "name",length = 32)
	private String name;//姓名

	@Column(name = "gender",length = 5)
	private int gender;//性别

	@Column(name = "age",length = 5)
	private int age;//年龄

	@ValidateEntity(required = true,errorRequiredMsg = "请填写手机号")
	@Column(name = "mobile",length = 64)
	private String mobile;//手机号

	@Column(name = "type",length = 5)
	private int type;//类型

	@ValidateEntity(required = true,errorRequiredMsg = "请填写价格")
	@Column(name = "price",length = 5)
	private BigDecimal price;//价格

	@ValidateEntity(required = true,errorRequiredMsg = "请填写身份证号")
	@Column(name = "card_id",length = 128)
	private String cardId;//身份证号

	@Column(name = "photo",length = 64)
	private String photo;//头像

	@ValidateEntity(required = true,errorRequiredMsg = "请填写居住地址")
	@Column(name = "address",length = 64)
	private String address;//居住地址

	@Column(name = "education",length = 5)
	private int education;//教育

	@Column(name = "status",length = 5)
	private int status;//状态

	public String getNo() {
		return no;
	}

	public void setNo(String no) {
		this.no = no;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getCardId() {
		return cardId;
	}

	public void setCardId(String cardId) {
		this.cardId = cardId;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getEducation() {
		return education;
	}

	public void setEducation(int education) {
		this.education = education;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "NurseWork{" +
				"no='" + no + '\'' +
				", name='" + name + '\'' +
				", gender=" + gender +
				", age=" + age +
				", mobile='" + mobile + '\'' +
				", type=" + type +
				", price=" + price +
				", cardId='" + cardId + '\'' +
				", photo='" + photo + '\'' +
				", address='" + address + '\'' +
				", education=" + education +
				", status=" + status +
				'}';
	}
}
