package io.github.jonatasreis.producer.service;

import io.github.jonatasreis.producer.queue.MessageQueueProvider;
import org.springframework.stereotype.Service;

@Service
public class SendQueueMessageService {
    private final MessageQueueProvider queueProvider;

    public SendQueueMessageService(MessageQueueProvider queueProvider) {
        this.queueProvider = queueProvider;
    }

    public void sendMessage(String destination, Object payload) {
        queueProvider.sendMessage(destination, payload);
    }
}
