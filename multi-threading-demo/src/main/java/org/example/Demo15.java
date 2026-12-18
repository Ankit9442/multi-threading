package org.example;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Demo15 {
    public static void main(String[] args)  {
        // Runnable vs Callable
        // Runnable does not return a value and cannot throw checked exceptions.
        // Exceptions thrown inside a Runnable task are not directly propagated to the calling thread.

        // Callable returns a value and can throw checked exceptions.
        // We can retrieve the result or handle exceptions using Future.get().

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        // Runnable
        try{
            executorService.execute(()->{
                int x = 10/0;
            });
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // callable
        Future<Integer> result =  executorService.submit(()->{
            return 10/0;
        });

        try{
            System.out.println(result.get());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        executorService.shutdown();
    }
}
