package com.utu.demo.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="pay_order")
@Data
public class Payorder {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer payorderid;

	private String orderid;

	private String userid;

	private String payway;

	@DateTimeFormat(pattern = "MM-dd")
	@JsonFormat(pattern = "MM-dd", timezone = "GMT+8")
	private Date paytime;

	private Integer payMoney;

	private String prepayid;

	private String paystatus;

	private String paytype;

	private Boolean isrefund;

	private String thriedTraidNo;

	private String errMsg;

	private String payMsg;
	/**
	 * 交易类型 1--支出  2--收入 3--充值 4--提现 5--订单退款 6--邀请
	 */
	private Integer dealType;


}
