package io.github.jonatasreis.consumer.repository;

import io.github.jonatasreis.consumer.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

}
