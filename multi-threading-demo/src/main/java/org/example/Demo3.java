package org.example;

public class Demo3 {

    public static void main(String[] args) {
        // creating a thread by implementing Runnable interface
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
