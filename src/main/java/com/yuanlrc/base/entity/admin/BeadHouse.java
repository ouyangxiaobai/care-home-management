package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 养老院实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_bead_house")
@EntityListeners(AuditingEntityListener.class)
public class BeadHouse extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int STATUS_NORMAL=0;

	public static final int STATUS_CLOSE_DOWN=1;

	@ValidateEntity(required = true,errorRequiredMsg = "请填写名称")
	@Column(name = "title",length = 64)
	private String title;//名称

	@ValidateEntity(required = true,errorRequiredMsg = "请填写地址")
	@Column(name = "address",length = 64)
	private String address;//地址

	@ValidateEntity(required = true,errorRequiredMsg = "请上传图片")
	@Column(name = "photo",length = 64)
	private String photo;//图片

	@ValidateEntity(required = true,errorRequiredMsg = "请填写联系方式")
	@Column(name = "mobile",length = 32)
	private String mobile;//联系方式

	@Column(name = "remark",length = 255)
	private String remark;//备注

	@Column(name = "status",length = 5)
	private int status;//状态

	@ValidateEntity(required = true,errorRequiredMsg = "请填写人数")
	@Column(name = "personal_num",length = 5)
	private int personalNum;//人数

	@ValidateEntity(required = true,errorRequiredMsg = "请填写类型")
	@Column(name = "type",length = 5)
	private String type;//类型

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getPersonalNum() {
		return personalNum;
	}

	public void setPersonalNum(int personalNum) {
		this.personalNum = personalNum;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
}
