package com.pratik;

import java.util.concurrent.*;

public class ExecutorServiceExample {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {
            int taskId = i;

            executor.submit(() -> {
                System.out.println(
                        "Task " + taskId +
                        " executed by " + Thread.currentThread().getName()
                );
            });
        }

        executor.shutdown();
    }
}