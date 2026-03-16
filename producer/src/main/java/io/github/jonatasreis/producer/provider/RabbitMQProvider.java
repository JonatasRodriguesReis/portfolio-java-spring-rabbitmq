package io.github.jonatasreis.producer.provider;

import io.github.jonatasreis.producer.queue.MessageQueueProvider;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("local")
public class RabbitMQProvider  implements MessageQueueProvider {
    private final RabbitTemplate rabbitTemplate;

    public RabbitMQProvider(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void sendMessage(String destination, Object payload) {
        rabbitTemplate.convertAndSend("", destination, payload);
        System.out.println("Message sent to RabbitMQ: " + payload.toString());
    }
}
