package org.example;

public class Demo08 {

    public static void main(String[] args) throws InterruptedException {

        // Race Condition
        Counter c = new Counter(0);

        Thread t1 = new Thread(()->{
            for(int i = 0 ; i<10000; i++){
                c.increment();
            }
        });

        Thread t2 = new Thread(()->{
            for(int i = 0 ; i<10000; i++){
                c.increment();
            }
        });

        t1.start();
        t2.start();


        t1.join();
        t2.join();

        System.out.println(c.getValue());

    }


}

class Counter {
    private int value = 0 ;

    Counter ( int value ){
        this.value = value;
    }

    public synchronized void increment(){
        value++;
    }

    public  synchronized int getValue(){
        return this.value;
    }

}
