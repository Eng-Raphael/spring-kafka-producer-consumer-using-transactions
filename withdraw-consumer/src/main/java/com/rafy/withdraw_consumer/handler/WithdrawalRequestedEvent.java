package com.rafy.withdraw_consumer.handler;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WithdrawalRequestedEvent {
	private String senderId;
	private String recepientId;
	private BigDecimal amount;

}
