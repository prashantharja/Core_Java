package com.MultiThreading.Practice;

public class SimpleThreadInstantiation {

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            System.out.println("Thread 1 is running");
        });

        Thread thread2 = new Thread(() -> {
            System.out.println("Thread 2 is running");
        });

        thread1.start();
        thread2.start();

        // Using lambda expression for a simple thread
        Thread thread3 = new Thread(() -> {
            System.out.println("Thread 3 is running");
        });
        thread3.start();

        Runnable r= () -> {
            System.out.println("Thread 4 is running");
        };

        Thread thread4 = new Thread(r);
        thread4.start();
    }
}
