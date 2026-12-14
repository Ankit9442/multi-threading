package org.example;

public class Demo09 {

    // Remove volatile keyword to see memory visibility
    public static volatile boolean flag = true;
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(()->{
            while(flag){

            }
            // If we remove volatile, Thread stopped line will never print
            System.out.println("Thread stopped");
        });

        t1.start();

        Thread.sleep(1000);

        flag = false;

        System.out.println("Running set to false");
    }
}
