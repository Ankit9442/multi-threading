package org.example;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Demo16 {
    public static void main(String[] args) {
        // Custom Thread Pool Executor
        ThreadPoolExecutor thPool = new  ThreadPoolExecutor(
                2 ,
                5 ,
                10 ,
                TimeUnit.SECONDS  ,
                new ArrayBlockingQueue<>(2));

        for(int i = 1 ; i<= 5 ; i++){
            int threadId = i;
            thPool.execute(()->{
                System.out.println("Task : " + threadId + " is performed by : " + Thread.currentThread().getName());
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        thPool.shutdown();

    }
}
