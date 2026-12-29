package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.util.List;

/**
 * 后台角色实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_role")
@EntityListeners(AuditingEntityListener.class)
public class Role extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int ROLE_STATUS_ON=0; //正常

	public static final int ROLE_STATUS_OFF=1;//冻结


	@ValidateEntity(required = true,errorRequiredMsg = "请填写角色名称")
	@Column(name = "name",nullable = false,length = 16)
	private String name;//角色名称


	@Column(name ="authority" )
	@ManyToMany(fetch = FetchType.EAGER)
	private List<Menu> authority;//权限


	@Column(name = "status",nullable = false,length = 2)
	private int status=ROLE_STATUS_ON;//状态


	@Column(name = "remark")
	private String remark;//备注


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Menu> getAuthority() {
		return authority;
	}

	public void setAuthority(List<Menu> authority) {
		this.authority = authority;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
}
