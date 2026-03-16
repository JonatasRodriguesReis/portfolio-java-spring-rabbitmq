package io.github.jonatasreis.consumer.service;

import io.github.jonatasreis.consumer.dto.NewProductDTO;
import io.github.jonatasreis.consumer.model.Product;
import io.github.jonatasreis.consumer.queue.MessageProcessor;
import io.github.jonatasreis.consumer.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CreateProductService implements MessageProcessor {

    private final ProductRepository repository;

    public CreateProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void process(NewProductDTO payload) {
        System.out.println("Processing new product: " + payload.toString());

        //Mapping dto to entity
        Product product = new Product();
        product.setName(payload.name());
        product.setPrice(payload.price());
        product.setDescription(payload.description());

        this.repository.save(product);
    }
}
