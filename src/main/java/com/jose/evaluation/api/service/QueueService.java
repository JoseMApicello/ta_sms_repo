package com.jose.evaluation.api.service;

import org.springframework.stereotype.Service;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class QueueService {
    private Queue<Object> queue = new ConcurrentLinkedQueue<>();
    public void addToQueue(Object item) {
        queue.add(item);
    }
    public Object getFromQueue() {
        return queue.poll();
    }
}