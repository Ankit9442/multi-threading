package org.example;

import java.util.concurrent.*;

public class Demo18 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // CompletableFuture
        // Creating CompletableFuture
        System.out.println("Creating CompletableFuture");
        // A. runAsync(Runnable) or  runAsync(Runnable , Executor)
        System.out.println("A. runAsync(Runnable) or  runAsync(Runnable , Executor)");
        CompletableFuture<Void> result1 = CompletableFuture.runAsync(()->{
            System.out.println(Thread.currentThread().getName() + " : processing via runAsync ") ;

        });
        result1.join();

        // B. supplyAsync(Supplier) or supplyAsync(Supplier , Executor)
        System.out.println("B. supplyAsync(Supplier) or supplyAsync(Supplier , Executor)");
        CompletableFuture<String> result2 = CompletableFuture.supplyAsync(()-> {
            System.out.println(Thread.currentThread().getName() + " : processing via supplyAsync") ;
            return "Processed by supplyAsync";
        } );
        System.out.println(result2.get());

        // C. completedFuture()
        System.out.println("C. completedFuture()");
        CompletableFuture<String> result3 = CompletableFuture.completedFuture("SUCCESS");
        System.out.println(result3.get());

        // D. new CompletableFuture()
        System.out.println("D. new CompletableFuture()");
        CompletableFuture<String>  result4 = new CompletableFuture<>();
        //result4.complete("Result 4 Done");
        result4.completeAsync(()->{
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Result 4 Done after 2 second";

        });

        System.out.println(result4.get());


        executorService.shutdown();
    }
}


