package com.example.springdevlab.kafka.producer;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService
{
	private final KafkaTemplate<String, String> kafkaTemplate;

	public void send(String message) {
		kafkaTemplate.send("practice-topic", message);
		System.out.println("sent Message : " + message);
	}
}
