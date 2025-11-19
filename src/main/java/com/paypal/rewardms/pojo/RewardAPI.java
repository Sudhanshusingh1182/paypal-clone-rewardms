package com.paypal.rewardms.pojo;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RewardAPI {
	private Long id;
	private Long userId;
	private Double points;
	private LocalDateTime createdDate;
	private Long transactionId;
}
