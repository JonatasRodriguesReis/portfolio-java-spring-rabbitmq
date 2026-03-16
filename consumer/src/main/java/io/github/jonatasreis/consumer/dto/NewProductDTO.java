package io.github.jonatasreis.consumer.dto;

public record NewProductDTO (
        String name,
        Double price,
        String description
){
    @Override
    public String toString() {
        return "Name: " + name + ", Price: " + price.toString() + ", Description: " + description;
    }
}

