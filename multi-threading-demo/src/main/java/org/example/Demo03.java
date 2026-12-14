package org.example;

public class Demo03 {

    public static void main(String[] args) {
        // creating a thread by implementing Runnable interface
        // Why we need Runnable interface when we have thread class
        // Multiple inheritance is not supported in java so we cannot extend multiple class
        // for example if Employee class has extended Person class then it cannot extend Thread class, so cannot create thread of Employee using Thread class
        // So java introduce Runnable interface
        // We want separation of Actual task and Task Worker
        // Runnable = Delivery task (what needs to be done).
        // Thread = Delivery worker (who performs the task).
        System.out.println("creating a thread by implementing Runnable interface");
        System.out.println(Thread.currentThread().getName() + " thread started");
        MyTask myTask = new MyTask();

        Thread t1 = new Thread(myTask);
        t1.setName("Child thread");
        t1.start();

        // Runnable is Functional Interface , so we can write it as a lambda experssion
        Thread t2 = new Thread(()->{
            System.out.println(Thread.currentThread().getName() + " running");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + " finished");
        });
        t2.setName("Thread 2");
        t2.start();


        System.out.println(Thread.currentThread().getName() + " thread finished");
    }
}

class MyTask implements Runnable {

    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName() + " running");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(Thread.currentThread().getName() + " finished");
    }
}
