package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 礼品领取实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_gift_collection")
@EntityListeners(AuditingEntityListener.class)
public class GiftCollection extends BaseEntity {

	private static final long serialVersionUID = 1L;


	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;//所属用户

	@ManyToOne
	@JoinColumn(name = "redeem_id")
	private Redeem redeem;//所属礼品

	@Column(name = "integral",length = 5)
	private int integral;//所需积分

	@Column(name = "status",length = 5)
	private int status;//状态

	@Transient
	private Long rid;//兑换物品id

	public Long getRid() {
		return rid;
	}

	public void setRid(Long rid) {
		this.rid = rid;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Redeem getRedeem() {
		return redeem;
	}

	public void setRedeem(Redeem redeem) {
		this.redeem = redeem;
	}

	public int getIntegral() {
		return integral;
	}

	public void setIntegral(int integral) {
		this.integral = integral;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
}
