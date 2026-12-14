package org.example;

public class Demo05 {
    public static void main(String[] args) throws InterruptedException {


        System.out.println(Thread.currentThread().getName() + " has started ");

        Thread t1 = new Thread(()->{
            System.out.println(Thread.currentThread().getName() + " started");
            try {
                Thread.sleep(2000); // goes to TIMED_WAITING state
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(Thread.currentThread().getName() + " finished");

        });

        t1.setName("Thread A");
        t1.start();

        t1.join(); // goes to WAITING State
        t1.join(1000);  // goes to TIMED_WAITING state
        System.out.println("Waited for 1 sec");

        System.out.println(Thread.currentThread().getName() + " has finished ");

    }
}
