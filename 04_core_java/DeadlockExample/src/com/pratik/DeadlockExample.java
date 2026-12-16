package com.pratik;


public class DeadlockExample {
    static final Object lock1 = new Object();
    static final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1 acquired Lock 1");

                synchronized (lock2) {
                    System.out.println("Thread 1 acquired Lock 2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2 acquired Lock 2");

                synchronized (lock1) {
                    System.out.println("Thread 2 acquired Lock 1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
