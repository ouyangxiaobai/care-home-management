package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.util.List;

/**
 * 后台用户实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_user")
@EntityListeners(AuditingEntityListener.class)
public class User extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public static final int USER_STATUS_ON=0; //正常

	public static final int USER_STATUS_OFF=1;//冻结


	public static final int USER_SEX_MAN=1;//男
	public static  final int USER_SEX_WOMAN=2;//女
	public static  final int USER_SEX_NOT=0;//未知


	@ValidateEntity(required = true,errorRequiredMsg = "用户名称不能为空")
	@Column(name = "name",length = 12,nullable = false)
	private String name;//用户名称

	@ValidateEntity(required = true,errorRequiredMsg = "用户密码不能为空")
	@Column(name = "password",length = 16,nullable = false)
	private String password;//用户密码

	@ValidateEntity(required = true,errorRequiredMsg = "邮箱不能为空")
	@Column(name = "email",length = 16,nullable = false)
	private String email;//用户邮箱

	@ValidateEntity(required = true,errorRequiredMsg = "手机号不能为空")
	@Column(name = "mobile",length = 16,nullable = false)
	private String mobile;//用户手机号

	//一个角色对应多个用户 一个用户对应一个角色
	@ManyToOne
	@JoinColumn(name = "role_id")
	private Role role;//所属角色

	@ValidateEntity(required = true,errorRequiredMsg = "用户头像不能为空")
	@Column(name = "head_pic",length = 255,nullable = false)
	private String headPic;//用户头像

	@Column(name = "sex",nullable = false,length = 2)
	private int sex=USER_SEX_NOT;//性别

	@Column(name = "status",nullable = false,length = 2)
	private int status=USER_STATUS_ON;//状态

	@Column(name = "integral",length = 5)
	private int integral;//积分

	public int getIntegral() {
		return integral;
	}

	public void setIntegral(int integral) {
		this.integral = integral;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public String getHeadPic() {
		return headPic;
	}

	public void setHeadPic(String headPic) {
		this.headPic = headPic;
	}

	public int getSex() {
		return sex;
	}

	public void setSex(int sex) {
		this.sex = sex;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
}
