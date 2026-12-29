package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * 费用方案体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_cost_scheme")
@EntityListeners(AuditingEntityListener.class)
public class CostScheme extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int USE_STATUS=0;
	public static final int NO_USE_STATUS=1;

	@ValidateEntity(required = true,errorRequiredMsg = "请填写名称")
	@Column(name = "name",length = 64)
	private String name;//名称

	@ValidateEntity(required = true,errorRequiredMsg = "请填写类型")
	@Column(name = "type",length = 64)
	private String type;//类型

	@ValidateEntity(required = true,errorRequiredMsg = "请填写总价格")
	@Column(name = "totalMoney",length = 5)
	private BigDecimal totalMoney;//总价格

	@Lob
	@ValidateEntity(required = true,errorRequiredMsg = "请填写描述")
	@Column(name = "detail",length = 255)
	private String  detail;//描述

	@Column(name = "status",length = 5)
	private int status;//状态

	@Column(name = "select_number",length = 5)
	private int selectNumber;//选择人数

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public BigDecimal getTotalMoney() {
		return totalMoney;
	}

	public void setTotalMoney(BigDecimal totalMoney) {
		this.totalMoney = totalMoney;
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getSelectNumber() {
		return selectNumber;
	}

	public void setSelectNumber(int selectNumber) {
		this.selectNumber = selectNumber;
	}
}
