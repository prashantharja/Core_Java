package com.Collections;
import java.util.*;
import java.util.concurrent.*;

public class HashMapAndConcurrentHashMapImpl {

    //this class demonstrates the differrence between HashMap and ConcurrentHashMap in Java.

    public static void main(String[] args) throws Exception {
        Map<String, Integer> plain = new HashMap<>();
        Map<String, Integer> concurrent = new ConcurrentHashMap<>();

        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                plain.merge("count", 1, Integer::sum);        // HashMap: unsafe
                concurrent.merge("count", 1, Integer::sum);   // CHM: atomic
            }
        };

        Thread t1 = new Thread(task), t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join();  t2.join();

        System.out.println("HashMap:           " + plain.get("count"));      // often less than 20000
        System.out.println("ConcurrentHashMap: " + concurrent.get("count")); // always 20000
    }
}

