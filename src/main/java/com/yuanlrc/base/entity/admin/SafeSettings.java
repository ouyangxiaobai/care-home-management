package com.yuanlrc.base.entity.admin;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 后台操作安全设置实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_safe_settings")
@EntityListeners(AuditingEntityListener.class)
public class SafeSettings extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@Column(name = "content")
	private String content;//ip列表

	@Column(name = "num")
	private int num;//最大次数

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}
}
