package org.example;

public class Demo10 {
    public static void main(String[] args) {

        // Producer-Consumer problem
        Box box = new Box();

        Thread t1 = new Thread(()->{
            for(int i = 1; i< 5; i++){
                try {
                    box.produce(i);
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        Thread t2 = new Thread(()->{
            for(int i = 1; i< 5; i++){
                try {
                    box.consume();
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        t1.start();
        t2.start();
    }
}

// Thread Communication
class Box {
    private int value = 0 ;
    private volatile  boolean flag = false ;

    public synchronized void produce( int value ) throws InterruptedException {
        while(flag){
            wait();
        }
        System.out.println("Produce : " + value);
        this.value = value;
        this.flag = true;
        notifyAll();
    }

    public synchronized void consume() throws InterruptedException {
        while(!flag){
            wait();
        }
        System.out.println("Consume : " + this.value);
        this.flag = false;
        notifyAll();
    }
}

// Naive Approach
//class Box {
//    private int value = 0 ;
//    private volatile  boolean flag = false ;
//
//    public void produce( int value ){
//        while(flag){
//            // Busy waiting
//        }
//        System.out.println("Produce : " + value);
//        this.value = value;
//        this.flag = true;
//    }
//
//    public void consume(){
//        while(!flag){
//            // Busy waiting
//        }
//        System.out.println("Consume : " + this.value);
//        this.flag = false;
//    }
//}

// Producer-Consumer problem
//class Box {
//    private int value = 0 ;
//    private volatile  boolean flag = false ;
//
//    public void produce( int value ){
//
//        System.out.println("Produce : " + value);
//        this.value = value;
//        this.flag = true;
//    }
//
//    public void consume(){
//
//        System.out.println("Consume : " + this.value);
//        this.flag = false;
//    }
//}

