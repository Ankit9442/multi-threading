package org.example;

public class Demo06 {
    public static void main(String[] args) throws InterruptedException {

        // Interrupted Method
        Thread t1 = new Thread(()->{
            System.out.println(Thread.currentThread().getName() + " started");
            while(!Thread.currentThread().isInterrupted() ){
                System.out.println(Thread.currentThread().getName() + " running....");
            }
            System.out.println(Thread.currentThread().getName() + " finished");
        });
        t1.setName("Thread A");
        t1.start();

        Thread.sleep(1000);

        t1.interrupt();


    }
}
