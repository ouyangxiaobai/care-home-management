package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 后台操作日志实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_log")
@EntityListeners(AuditingEntityListener.class)
public class OperatorLog extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@Column(name = "operator_name")
	private String operatorNamer; //操作人

	@Column(name = "content")
	private String content;//操作内容

	@Column(name = "ip")
	private String ip;//ip地址

	public String getOperatorNamer() {
		return operatorNamer;
	}

	public void setOperatorNamer(String operatorNamer) {
		this.operatorNamer = operatorNamer;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}
}
