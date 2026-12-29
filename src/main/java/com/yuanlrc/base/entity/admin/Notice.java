package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 公告实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_notice")
@EntityListeners(AuditingEntityListener.class)
public class Notice extends BaseEntity {

	private static final long serialVersionUID = 1L;


	@ValidateEntity(required = true,errorRequiredMsg = "请填写公告标题")
	@Column(name = "title")
	private String title;//公告标题

	@Column(name = "type")
	private int type;//公告类型

	@Column(name = "sort")
	private int sort;//排序

	@ValidateEntity(required = true,errorRequiredMsg = "请填写公告内容")
	@Lob
	@Column(name = "content")
	private String content;//公告内容

	@Column(name = "status")
	private int status;//状态

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public int getSort() {
		return sort;
	}

	public void setSort(int sort) {
		this.sort = sort;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
}
