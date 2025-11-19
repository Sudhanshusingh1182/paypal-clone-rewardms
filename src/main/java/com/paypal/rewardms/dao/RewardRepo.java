package com.paypal.rewardms.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.paypal.rewardms.entity.Reward;

@Repository
public interface RewardRepo extends JpaRepository<Reward, Long> {
	
	List<Reward> findByUserId(Long userId);
	
	Boolean existsByTransactionId(Long transactionId);
}
