package org.example;

import java.util.List;
import java.util.Scanner;
import java.util.concurrent.*;

public class Demo17 {
    public static void main(String[] args) {
        // Different Thread Pools

        StringBuilder s = new StringBuilder(
                """
          Press 1 : for Fixed Thread Pool (2)
          Press 2 : for Single Thread Pool
          Press 3 : for Cached Thread Pool
          Press 4 : for Schduled Thread Pool         
                        """
        );
        System.out.println(s);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int userValue = sc.nextInt();

        String msg  =  switch (userValue){
            case 1 -> "Executing Fixed Thread Pool (2)...";
            case 2 -> "Single Thread Pool";
            case 3 -> "Cached Thread Pool";
            case 4 -> "Schduled Thread Pool";
            default -> throw new IllegalArgumentException("Invalid choice");
        };

        System.out.println(msg);

        ExecutorService ex1 = Executors.newFixedThreadPool(2);
        // Creates a thread pool with a fixed number of 2 threads.
        // At most 2 tasks execute concurrently; remaining tasks wait in the queue.

        ExecutorService ex2 = Executors.newSingleThreadExecutor();
        // Creates a single-thread executor.
        // Executes tasks sequentially, one at a time, using a single worker thread.

        ExecutorService ex3 = Executors.newCachedThreadPool();
        // Creates new threads as needed and reuses previously idle threads.
        // Suitable for handling multiple short-lived asynchronous tasks.

        ScheduledExecutorService  ex4 = Executors.newScheduledThreadPool(2);
        // Creates a scheduled thread pool with 2 core threads.
        // Supports executing tasks after a delay or periodically.

        if (userValue == 4) {
            System.out.println("Task 1 is schedule to execute after 3 seconds");
            System.out.println("Task 2 is scheduled to execute after 1 seconds and then at a fixed rate every 2 seconds.");
            System.out.println("Task 3 is scheduled to execute after 1 seconds and then with a delay of 2 seconds.");
            ex4.schedule(()->{
                System.out.println(Thread.currentThread().getName() + " : this 1 task was scheduled to be execute after 3 second and now it is executing  after 3 seconds");
            } , 3 , TimeUnit.SECONDS);

            ex4.scheduleAtFixedRate(() -> {
                System.out.println(Thread.currentThread().getName() + " : Task 2 is executing at a fixed rate every 2 seconds.");
            }, 1, 2, TimeUnit.SECONDS);

            ex4.scheduleWithFixedDelay(()->{
                System.out.println(Thread.currentThread().getName() + " : Task 3 is executing with a delay of 2 seconds.");
            } , 1 , 2 , TimeUnit.SECONDS );

        }else{
            List<Callable<Integer>> tasks = List.of(
                    ()-> {
                        int res = 11 ;
                        Thread.sleep(2000);
                        System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                        return res;
                    },

                    ()-> {
                        int res = 22 ;
                        Thread.sleep(3000);
                        System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                        return res;
                    },

                    ()-> {
                        int res = 33 ;
                        Thread.sleep(1000);
                        System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                        return res;
                    },
                    ()-> {
                        int res = 44 ;
                        Thread.sleep(1200);
                        System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                        return res;
                    },

                    ()-> {
                        int res = 55 ;
                        Thread.sleep(3000);
                        System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                        return res;
                    },

                    ()-> {
                        int res = 66 ;
                        Thread.sleep(100);
                        System.out.println(Thread.currentThread().getName() + " : is performing return of " + res);
                        return res;
                    }

            );

            List<Future<Integer>> taskResult = null;
            try {
                taskResult =  switch (userValue){
                    case 1 -> ex1.invokeAll(tasks);
                    case 2 -> ex2.invokeAll(tasks);
                    case 3 -> ex3.invokeAll(tasks);
                    default -> throw new IllegalArgumentException("Invalid choice");
                };
            }catch ( Exception e) {
                throw new RuntimeException(e);
            }

        }

        // Keep the application running for 15 seconds
        try {
            Thread.sleep(15000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            ex1.shutdown();
            ex2.shutdown();
            ex3.shutdown();
            ex4.shutdown();
        }

    }
}
