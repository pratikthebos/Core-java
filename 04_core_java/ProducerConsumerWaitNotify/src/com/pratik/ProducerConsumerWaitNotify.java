package com.pratik;

import java.util.*;

public class ProducerConsumerWaitNotify {

    static class SharedBuffer {
        private final Queue<Integer> queue = new LinkedList<>();
        private final int capacity = 3;

        public synchronized void produce(int value)
                throws InterruptedException {

            while (queue.size() == capacity) {
                wait();
            }

            queue.offer(value);

            System.out.println("Produced: " + value);

            notifyAll();
        }

        public synchronized int consume()
                throws InterruptedException {

            while (queue.isEmpty()) {
                wait();
            }

            int value = queue.poll();

            System.out.println("Consumed: " + value);

            notifyAll();

            return value;
        }
    }

    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}
