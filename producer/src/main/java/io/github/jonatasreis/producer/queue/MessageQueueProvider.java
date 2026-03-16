package io.github.jonatasreis.producer.queue;

public interface MessageQueueProvider {
    public void sendMessage(String destination, Object payload);
}
