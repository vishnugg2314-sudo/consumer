package com.example.artemis_consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.annotation.EnableJms;

@SpringBootApplication
@EnableJms
public class ArtemisConsumerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ArtemisConsumerApplication.class, args);
	}

}
