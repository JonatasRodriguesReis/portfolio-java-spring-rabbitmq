package io.github.jonatasreis.producer.provider;

import io.github.jonatasreis.producer.queue.MessageQueueProvider;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("test")
public class InMemoryQueueProvider implements MessageQueueProvider {
    private final List<String> messages;

    public InMemoryQueueProvider() {
        this.messages = new java.util.ArrayList<>();
    }

    @Override
    public void sendMessage(String destination, Object payload) {
        this.messages.add("Destination: " + destination + ", Payload: " + payload.toString());
        System.out.println("Message sent to In Memory Queue: " + payload.toString());
    }
}
