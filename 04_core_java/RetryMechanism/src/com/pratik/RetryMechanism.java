package com.pratik;


public class RetryMechanism {

    public static void executeWithRetry(
        Runnable task, int maxAttempts
    ) {
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                System.out.println("Attempt: " + attempt);

                task.run();

                System.out.println("Task completed successfully");
                return;

            } catch (RuntimeException e) {
                System.out.println("Failed: " + e.getMessage());

                if (attempt == maxAttempts) {
                    System.out.println("All retry attempts failed");
                }
            }
        }
    }

    public static void main(String[] args) {
        final int[] count = {0};

        executeWithRetry(() -> {
            count[0]++;

            if (count[0] < 3) {
                throw new RuntimeException("Temporary failure");
            }

            System.out.println("Processing completed");
        }, 3);
    }
}
