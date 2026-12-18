package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Demo14 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // Future and callable

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        // executorService.execute(Runnable);
        // executorService.submit(Callable <T> task)
        Future<Integer> result = executorService.submit(()->{
            try{
                Thread.sleep(2000);
            }catch (InterruptedException ex){}

            return 123;
        });
        System.out.println("Waiting for result...");
        System.out.println("Result : " + result.get());
        executorService.shutdown();


        System.out.println("Starting new executor");
        ExecutorService pool = Executors.newFixedThreadPool(2);

        List<Callable<Integer>> tasks = List.of(
                ()-> {
                    int res = 11 ;
                    Thread.sleep(2000);
                    System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                    return res;
                },

                ()-> {
                    int res = 22 ;
                    Thread.sleep(5000);
                    System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                    return res;
                },

                ()-> {
                    int res = 33 ;
                    System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                    return res;
                },
                ()-> {
                    int res = 44 ;
                    System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                    return res;
                },

                ()-> {
                    int res = 55 ;
                    System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                    return res;
                },

                ()-> {
                    int res = 66 ;
                    System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                    return res;
                }

        );

        List<Future<Integer>> taskResult =  pool.invokeAll(tasks);
        for (Future<Integer> integerFuture : taskResult) {
            System.out.println(integerFuture.get());
        }


        pool.shutdown();


    }
}
