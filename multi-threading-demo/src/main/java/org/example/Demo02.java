package org.example;

public class Demo02 {

    public static void main(String[] args) {

        // Creating a thread by extending thread class
        System.out.println("Creating a thread by extending thread class");
        System.out.println(Thread.currentThread().getName() + " thread started");
        PrintingNumbers threadA = new PrintingNumbers();
        threadA.setName("Child thread");
        threadA.start();
        System.out.println(Thread.currentThread().getName() + " thread finished");
    }
}

class PrintingNumbers extends Thread {
    @Override
    public void run (){
        System.out.println(Thread.currentThread().getName() + " running");
        for(int i = 0 ; i<5 ; i++){
            System.out.println(i);
        }
        System.out.println(Thread.currentThread().getName() + " finished");
    }
}

