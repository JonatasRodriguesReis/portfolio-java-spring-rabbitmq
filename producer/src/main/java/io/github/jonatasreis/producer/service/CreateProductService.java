package io.github.jonatasreis.producer.service;

import io.github.jonatasreis.producer.dto.CreateProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateProductService {
    private final SendQueueMessageService sendQueueMessage;
    @Value("${spring.queue.name}")
    private String queueName;

    public String createProduct(CreateProductDTO dto){
        System.out.println("Creating product with name: " + dto.name() + " and price: " + dto.price() + " and description: " + dto.description());
        //Send queue message
        sendQueueMessage.sendMessage(queueName, dto);

        return "Product created successfully";
    }

}
