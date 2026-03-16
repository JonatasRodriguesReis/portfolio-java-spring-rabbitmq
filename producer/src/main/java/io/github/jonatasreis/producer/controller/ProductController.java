package io.github.jonatasreis.producer.controller;

import io.github.jonatasreis.producer.dto.CreateProductDTO;
import io.github.jonatasreis.producer.service.CreateProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final CreateProductService productService;

    @PostMapping
    public ResponseEntity<Void> createProduct(@RequestBody CreateProductDTO dto){
        var result = productService.createProduct(dto);
        return ResponseEntity.ok().build();
    }
}
