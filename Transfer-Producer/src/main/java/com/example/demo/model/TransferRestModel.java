package com.example.demo.model;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TransferRestModel {
	private String senderId;
	private String recepientId;
	private BigDecimal amount;
}
