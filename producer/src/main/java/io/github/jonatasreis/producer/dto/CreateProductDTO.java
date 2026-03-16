package io.github.jonatasreis.producer.dto;

public record CreateProductDTO (
    String name,
    Double price,
    String description
){
    @Override
    public String toString() {
        return "Name: " + name + ", Price: " + price.toString() + ", Description: " + description;
    }
}

