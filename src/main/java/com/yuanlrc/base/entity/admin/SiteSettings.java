package com.yuanlrc.base.entity.admin;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 后台操作网站设置实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_site_settings")
@EntityListeners(AuditingEntityListener.class)
public class SiteSettings extends BaseEntity {

	private static final long serialVersionUID = 1L;


	@Column(name = "site_name")
	private String siteName; //网站名称

	@Column(name = "logo")
	private String logo;//网站的logo

	@Column(name = "key_word")
	private String keys;//关键字

	@Column(name = "describes")
	private String describes;//网站的描述

	@Column(name = "upload_url")
	private String uploadUrl;//上传路径

	@Column(name = "copyright")
	private String copyright;//网站版权

	@Column(name = "bah")
	private String bah;//备案号

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getLogo() {
		return logo;
	}

	public void setLogo(String logo) {
		this.logo = logo;
	}

	public String getKeys() {
		return keys;
	}

	public void setKeys(String keys) {
		this.keys = keys;
	}

	public String getDescribes() {
		return describes;
	}

	public void setDescribes(String describes) {
		this.describes = describes;
	}

	public String getUploadUrl() {
		return uploadUrl;
	}

	public void setUploadUrl(String uploadUrl) {
		this.uploadUrl = uploadUrl;
	}

	public String getCopyright() {
		return copyright;
	}

	public void setCopyright(String copyright) {
		this.copyright = copyright;
	}

	public String getBah() {
		return bah;
	}

	public void setBah(String bah) {
		this.bah = bah;
	}
}
