package org.example;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Demo19 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // CompletableFuture
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(()->{
            System.out.println("Supply : " + Thread.currentThread().getName());
            return 568;
        });

        // thenApply(), thenAccept() and thenRun()

        // thenApply() - Receives the previous result and returns a new result.
        CompletableFuture<Integer> molankFuture = future.thenApply((a)->{

            int sum = a , current_sum = 0  ;
            while( sum > 9  ){
                current_sum = 0 ;
                while( a > 0  ){
                    current_sum = current_sum + a / 10 ;
                    a = a%10;
                }
                sum = current_sum;
                a = current_sum;
            }
            return sum ;
        });

    }
}
