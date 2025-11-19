package com.paypal.rewardms.service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.paypal.rewardms.dao.RewardRepo;
import com.paypal.rewardms.entity.Reward;
import com.paypal.rewardms.error.ErrorDetail;
import com.paypal.rewardms.pojo.GenericResponse;
import com.paypal.rewardms.pojo.RewardAPI;
import com.paypal.rewardms.pojo.RewardListResponse;
import com.paypal.rewardms.pojo.SendRewardRequest;
import com.paypal.rewardms.utils.StringUtils;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RewardServiceImpl {

	@Autowired
	private RewardRepo rewardRepo;

	public GenericResponse sendReward(SendRewardRequest sendRewardRequest) {
		log.debug("sendReward:: sendRewardRequest: {}", sendRewardRequest);
		try {
			Reward reward = Reward.builder().userId(sendRewardRequest.getUserId()).points(sendRewardRequest.getPoints())
					.transactionId(sendRewardRequest.getTransactionId()).createdDate(LocalDateTime.now()).build();

			rewardRepo.save(reward);

			return GenericResponse.builder().success(true).build();

		} catch (Exception e) {
			log.error(StringUtils.ERROR_STR, e.getClass(), e.getLocalizedMessage(), e);
			return GenericResponse.builder().success(false)
					.errorDetailList(Arrays.asList(ErrorDetail.INTERNAL_SERVER_ERROR)).build();
		}
	}

	public RewardListResponse getRewardsByUserId(Long userId) {
		try {
			log.debug("getRewardsByUserId:: userId: {}", userId);

			List<Reward> rewardList = rewardRepo.findByUserId(userId);

			List<RewardAPI> rewardAPIList = rewardList.stream().map(reward -> {
				return RewardAPI.builder().id(reward.getId()).userId(reward.getUserId()).points(reward.getPoints())
						.transactionId(reward.getTransactionId()).createdDate(reward.getCreatedDate()).build();
			}).toList();

			return RewardListResponse.builder().rewardAPIList(rewardAPIList).build();

		} catch (Exception e) {
			log.error(StringUtils.ERROR_STR, e.getClass(), e.getLocalizedMessage(), e);
			return RewardListResponse.builder().errorDetailList(Arrays.asList(ErrorDetail.INTERNAL_SERVER_ERROR))
					.build();
		}
	}
	
	public RewardListResponse getAllRewards() {
		try {
			log.debug("getAllRewards:: Service layer");

			List<Reward> rewardList = rewardRepo.findAll();

			List<RewardAPI> rewardAPIList = rewardList.stream().map(reward -> {
				return RewardAPI.builder().id(reward.getId()).userId(reward.getUserId()).points(reward.getPoints())
						.transactionId(reward.getTransactionId()).createdDate(reward.getCreatedDate()).build();
			}).toList();

			return RewardListResponse.builder().rewardAPIList(rewardAPIList).build();

		} catch (Exception e) {
			log.error(StringUtils.ERROR_STR, e.getClass(), e.getLocalizedMessage(), e);
			return RewardListResponse.builder().errorDetailList(Arrays.asList(ErrorDetail.INTERNAL_SERVER_ERROR))
					.build();
		}
	}
}
