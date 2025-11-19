package com.paypal.rewardms.kafka;

import java.time.LocalDateTime;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.paypal.rewardms.dao.RewardRepo;
import com.paypal.rewardms.entity.Reward;
import com.paypal.rewardms.pojo.Transaction;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class RewardConsumer {

	private final RewardRepo rewardRepo;

	private final ObjectMapper objectMapper;

	public RewardConsumer(RewardRepo rewardRepo, ObjectMapper objectMapper) {
		this.rewardRepo = rewardRepo;
		this.objectMapper = new ObjectMapper();
		this.objectMapper.registerModule(new JavaTimeModule());
		this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
	}

	@KafkaListener(topics = "txn-initiated", groupId = "reward-group")
	public void consumeTransaction(String message) throws JsonProcessingException {
		Transaction transaction = objectMapper.readValue(message, Transaction.class);
		log.debug("consumeTransaction:: Deserialized Transaction: {}", transaction);

		try {
			if (rewardRepo.existsByTransactionId(transaction.getId())) {
				log.debug("consumeTransaction:: Reward already exists for the transaction : {}", transaction.getId());
				return;
			}

			Reward reward = Reward.builder().userId(transaction.getSenderId()).points(transaction.getAmount() * 100)
					.createdDate(LocalDateTime.now()).transactionId(transaction.getId()).build();

			rewardRepo.save(reward);
			log.debug("consumeTransaction:: Reward saved: {}", reward);
		} catch (Exception e) {
			log.error("consumeTransaction:: Failed to process transaction: {}", transaction.getId(), e.getMessage());
			throw e;
		}

	}

}
