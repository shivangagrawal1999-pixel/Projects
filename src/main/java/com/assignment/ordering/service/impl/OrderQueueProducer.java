package com.assignment.ordering.service.impl;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class OrderQueueProducer {

    private final BlockingQueue<Long> queue = new LinkedBlockingQueue<>();

    public void sendOrder(Long orderId) {
        queue.add(orderId);
    }

    public BlockingQueue<Long> getQueue() {
        return queue;
    }
}