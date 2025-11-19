package com.paypal.rewardms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.paypal.rewardms.pojo.GenericResponse;
import com.paypal.rewardms.pojo.RewardListResponse;
import com.paypal.rewardms.pojo.SendRewardRequest;
import com.paypal.rewardms.service.RewardServiceImpl;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class RewardController {

	@Autowired
	private RewardServiceImpl rewardServiceImpl;

	@PostMapping("/api/rewardms/v1/reward")
	public GenericResponse sendReward(@RequestBody SendRewardRequest sendRewardRequest) {
		long currentTime = System.currentTimeMillis();
		try {
			return rewardServiceImpl.sendReward(sendRewardRequest);
		} finally {
			log.debug("Time taken to sendReward: {}", (System.currentTimeMillis() - currentTime));
		}
	}

	@GetMapping("/api/rewardms/v1/rewardsbyuserid")
	public RewardListResponse getRewardsByuserId(@RequestParam(name = "userId") Long userId) {
		long currentTime = System.currentTimeMillis();
		try {
			return rewardServiceImpl.getRewardsByUserId(userId);
		} finally {
			log.debug("Time taken to getRewardsByuserId: {}", (System.currentTimeMillis() - currentTime));
		}
	}
	
	@GetMapping("/api/rewardms/v1/rewards")
	public RewardListResponse getAllRewards() {
		long currentTime = System.currentTimeMillis();
		try {
			return rewardServiceImpl.getAllRewards();
		} finally {
			log.debug("Time taken to getAllRewards: {}", (System.currentTimeMillis() - currentTime));
		}
	}
}
