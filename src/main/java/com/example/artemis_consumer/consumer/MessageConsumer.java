package com.example.artemis_consumer.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

    private static final Logger log = LoggerFactory.getLogger(MessageConsumer.class);

    @JmsListener(destination = "${app.queue.name}")
    public void receive(String message) {
        log.info("📥 Received: '{}'", message);
    }
}
