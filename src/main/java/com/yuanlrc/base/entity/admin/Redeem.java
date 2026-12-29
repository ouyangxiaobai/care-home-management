package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 积分兑换实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_redeem")
@EntityListeners(AuditingEntityListener.class)
public class Redeem extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int USER_STATUS_ON=0; //正常

	public static final int USER_STATUS_OFF=1;//冻结


	@ValidateEntity(required = true,errorRequiredMsg = "请填写礼品名称")
	@Column(name = "name",length = 64)
	private String name;//礼品名称

	@ValidateEntity(required = true,errorRequiredMsg = "请上传礼品图片")
	@Column(name ="photo",length = 64)
	private String photo;//礼品图片

	@ValidateEntity(required = true,errorRequiredMsg = "请填写礼品类型")
	@Column(name = "type",length = 64)
	private String type;//礼品类型

	@ValidateEntity(required = true,errorRequiredMsg ="请填写备注")
	@Column(name = "remark",length = 255)
	private String remark;//备注

	@Column(name = "integral",length = 5)
	private int integral;//所属积分

	@Column(name = "number",length = 5)
	private int number;//数量

	@Column(name = "status",length = 5)
	private int status;//状态


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public int getIntegral() {
		return integral;
	}

	public void setIntegral(int integral) {
		this.integral = integral;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
}
