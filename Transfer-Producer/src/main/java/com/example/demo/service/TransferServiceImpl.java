package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.example.demo.error.TransferServiceException;
import com.example.demo.events.WithDrawRequestedEvent;
import com.example.demo.model.TransferRestModel;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TransferServiceImpl implements TransferService {

	private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

	private KafkaTemplate<String, Object> kafkaTemplate;

	private Environment environment;

	private RestTemplate restTemplate;

	@Transactional(value = "kafkaTransactionManager")
	@Override
	public boolean transfer(TransferRestModel transferRestModel) {

		WithDrawRequestedEvent withDrawRequestedEvent = new WithDrawRequestedEvent(transferRestModel.getSenderId(),
				transferRestModel.getRecepientId(), transferRestModel.getAmount());

//		DepositRequestedEvent depositRequestedEvent = new DepositRequestedEvent(transferRestModel.getSenderId(),
//				transferRestModel.getRecepientId(), transferRestModel.getAmount());

		try {
			kafkaTemplate.send(environment.getProperty("withdraw-money-topic", "withdraw-money-topic"),
					withDrawRequestedEvent);
			LOGGER.info("Sent event to withdrawal topic.");

//			kafkaTemplate.send(environment.getProperty("deposit-money-topic", "deposit-money-topic"),
//					depositRequestedEvent);
			LOGGER.info("Sent event to deposit topic");

		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			throw new TransferServiceException(e);
		}

		return true;
	}

}
