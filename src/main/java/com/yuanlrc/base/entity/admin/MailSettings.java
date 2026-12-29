package com.yuanlrc.base.entity.admin;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 后台操作邮箱设置实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_mail_settings")
@EntityListeners(AuditingEntityListener.class)
public class MailSettings extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@Column(name = "type")
	private String type;//邮件发送类型 比如QQ 163  126

	@Column(name = "smtp")
	private String smtp;//SMTP服务

	@Column(name = "email_port")
	private int emailPort;//邮箱端口

	@Column(name = "email")
	private String email;//邮箱账号

	@Column(name = "auth_code")
	private String authCode;//邮箱授权码

	@Column(name = "addressee")
	private String addressee;//收件人

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getSmtp() {
		return smtp;
	}

	public void setSmtp(String smtp) {
		this.smtp = smtp;
	}

	public int getEmailPort() {
		return emailPort;
	}

	public void setEmailPort(int emailPort) {
		this.emailPort = emailPort;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAuthCode() {
		return authCode;
	}

	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

	public String getAddressee() {
		return addressee;
	}

	public void setAddressee(String addressee) {
		this.addressee = addressee;
	}
}
