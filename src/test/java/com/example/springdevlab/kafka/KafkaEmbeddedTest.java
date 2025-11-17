package com.example.springdevlab.kafka;

import com.example.springdevlab.kafka.producer.KafkaProducerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;

@SpringBootTest
@EmbeddedKafka(partitions = 1, topics = "practice-topic")
public class KafkaEmbeddedTest
{
	@Autowired
	KafkaProducerService producer;

	@Test
	void testKafka() {
		producer.send("Hello from Embedded Kafka!");
		producer.send("Practice Kafka Test.");
	}
}
