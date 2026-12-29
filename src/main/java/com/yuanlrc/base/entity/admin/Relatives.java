package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 老人亲属实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_relatives")
@EntityListeners(AuditingEntityListener.class)
public class Relatives extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@ValidateEntity(required = true,errorRequiredMsg = "请填写姓名")
	@Column(name = "name",length = 16)
	private String name;//姓名

	@Column(name = "age",length = 5)
	private String age;//年龄

	@Column(name = "gender",length = 5)
	private int gender;//性别

	@ValidateEntity(required = true,errorRequiredMsg = "请填写联系方式")
	@Column(name = "mobile",length = 64)
	private String mobile;//联系方式

	@ValidateEntity(required = true,errorRequiredMsg = "请填写居住地址")
	@Column(name = "address",length = 64)
	private String address;//居住地址

	@ValidateEntity(required = true,errorRequiredMsg = "请填写关系")
	@Column(name = "relation",length = 12)
	private String relation;//关系

	@ValidateEntity(required = true,errorRequiredMsg = "请填写身份证号")
	@Column(name = "card_id",length = 64)
	private String cardId;//身份证号

	@ValidateEntity(required = true,errorRequiredMsg = "请填写公司名称")
	@Column(name = "company_name",length = 64)
	private String companyName;//公司名称

	@ValidateEntity(required = true,errorRequiredMsg = "请填写公司电话")
	@Column(name = "company_phone",length = 64)
	private String companyPhone;//公司电话

	@ManyToOne
	@JoinColumn(name = "old_people_id")
	private OldPeople oldPeople;

	public OldPeople getOldPeople() {
		return oldPeople;
	}

	public void setOldPeople(OldPeople oldPeople) {
		this.oldPeople = oldPeople;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public int getGender() {
		return gender;
	}

	public void setGender(int gender) {
		this.gender = gender;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getRelation() {
		return relation;
	}

	public void setRelation(String relation) {
		this.relation = relation;
	}

	public String getCardId() {
		return cardId;
	}

	public void setCardId(String cardId) {
		this.cardId = cardId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyPhone() {
		return companyPhone;
	}

	public void setCompanyPhone(String companyPhone) {
		this.companyPhone = companyPhone;
	}

	@Override
	public String toString() {
		return "Relatives{" +
				"name='" + name + '\'' +
				", age='" + age + '\'' +
				", gender=" + gender +
				", mobile='" + mobile + '\'' +
				", address='" + address + '\'' +
				", relation='" + relation + '\'' +
				", cardId='" + cardId + '\'' +
				", companyName='" + companyName + '\'' +
				", companyPhone='" + companyPhone + '\'' +
				'}';
	}
}
