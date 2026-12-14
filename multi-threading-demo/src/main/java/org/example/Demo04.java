package org.example;

public class Demo04 {
    public static void main(String[] args) throws InterruptedException {

        // Life Cylce of Thread
        // NEW, RUNNABLE, BLOCKED , TIMED_WAITING ,WAITING, TERMINATED
        Thread t1 = new Thread(()->{
            System.out.println(Thread.currentThread().getState()); // RUNNABLE
            try {
                Thread.sleep(1000);  // TIMED_WAITING
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        System.out.println(t1.getState()); // NEW
        t1.start();
        t1.join();
        System.out.println(t1.getState());  // TERMINATED
    }
}
