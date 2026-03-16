package io.github.jonatasreis.consumer.queue;

import io.github.jonatasreis.consumer.dto.NewProductDTO;

public interface MessageProcessor {
    void process(NewProductDTO payload);
}
