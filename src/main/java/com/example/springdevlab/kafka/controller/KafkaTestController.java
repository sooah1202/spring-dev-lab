package com.example.springdevlab.kafka.controller;

import com.example.springdevlab.kafka.producer.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class KafkaTestController
{
	private final KafkaProducerService producerService;

	@GetMapping("/send")
	public String send(@RequestParam String msg) {
		producerService.send(msg);
		return "Message Sent : " + msg;
	}
}
