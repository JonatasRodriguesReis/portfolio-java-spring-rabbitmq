package io.github.jonatasreis.consumer.provider;

import io.github.jonatasreis.consumer.dto.NewProductDTO;
import io.github.jonatasreis.consumer.queue.MessageProcessor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("local")
public class RabbitMQProvider {
    private final MessageProcessor messageProcessor;
    //create as const
    private String queueName;

    public RabbitMQProvider(MessageProcessor messageProcessor) {
        this.messageProcessor = messageProcessor;
    }

    @RabbitListener(
            queues = "${spring.queue.name}",
            concurrency = "3-10"
    )
    public void receive(NewProductDTO payload) {
        messageProcessor.process(payload);
    }
}
