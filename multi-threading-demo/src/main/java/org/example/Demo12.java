package org.example;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Demo12 {
    public static void main(String[] args) {
        ResourceBox r = new ResourceBox();
        Thread t1 = new Thread(()->{
            r.execute();
        });

        Thread t2 = new Thread(()->{
            r.execute();
        });

        Thread t3 = new Thread(()->{
            r.execute();
        });

        t1.start();
        t2.start();
        t3.start();

    }
}

class ResourceBox {

    Lock lock = new ReentrantLock();

    public void execute()  {
        System.out.println(Thread.currentThread().getName() + " trying to acquire the lock");

        try {
            if(lock.tryLock(3 , TimeUnit.SECONDS)){
                try{
                    System.out.println(Thread.currentThread().getName() + " get the lock");
                    Thread.sleep(1000);
                    System.out.println( Thread.currentThread().getName() + " running....");
                    Thread.sleep(1000);
                    System.out.println(Thread.currentThread().getName() +  " finished");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                finally {
                    lock.unlock();
                }
            }else{
                System.out.println(Thread.currentThread().getName() + " did not get the lock");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

//    public void execute(){
//        System.out.println(Thread.currentThread().getName() + " trying to acquire the lock");
//
//        if(lock.tryLock()){
//            try{
//
//                Thread.sleep(1000);
//                System.out.println( Thread.currentThread().getName() + " running....");
//                Thread.sleep(1000);
//                System.out.println(Thread.currentThread().getName() +  " finished");
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            finally {
//                lock.unlock();
//            }
//        }else{
//            System.out.println(Thread.currentThread().getName() + " did not get the lock");
//        }
//
//    }

//    public void execute(){
//        System.out.println(Thread.currentThread().getName() + " trying to acquire the lock");
//        lock.lock();
//        try{
//
//            Thread.sleep(2000);
//            System.out.println( Thread.currentThread().getName() + " running....");
//            Thread.sleep(1000);
//            System.out.println(Thread.currentThread().getName() +  " finished");
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        finally {
//            lock.unlock();
//        }
//    }
}