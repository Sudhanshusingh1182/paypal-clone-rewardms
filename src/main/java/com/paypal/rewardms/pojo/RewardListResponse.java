package com.paypal.rewardms.pojo;

import java.util.List;

import com.paypal.rewardms.error.ErrorDetail;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RewardListResponse {
	private List<RewardAPI> rewardAPIList;
	private List<ErrorDetail> errorDetailList;
}
