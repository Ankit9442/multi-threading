package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Demo13 {

    public static void main(String[] args) {
        // Executor Framework
        ExecutorService executor = Executors.newFixedThreadPool(2);
        for(int i = 1 ; i<= 5 ; i++){
            int thredId = i;
            executor.execute(()->{
                System.out.println("Task : " + thredId + " is performed by : " + Thread.currentThread().getName());
            });
        }
        executor.shutdown();

    }
}
