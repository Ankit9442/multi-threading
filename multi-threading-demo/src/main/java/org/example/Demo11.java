package org.example;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Demo11 {

    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount(700);
        Thread t1 = new Thread(()->{
            try {
                account.withdraw(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t2 = new Thread(()->{
            try {
                account.withdraw(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Balance : " + account.getBalance());
    }
}

class BankAccount{

    private int balance;
    private Lock lock =  new ReentrantLock();

    BankAccount(int initialBalance){
        this.balance = initialBalance;
    }

    public int getBalance(){
        return this.balance;
    }

    public void withdraw( int amount) throws InterruptedException {

        System.out.println( Thread.currentThread().getName() + " trying to get lock ");
        if(lock.tryLock(1 , TimeUnit.SECONDS)){

            System.out.println( Thread.currentThread().getName() + " get lock ");
            try{
                if(balance < amount ){
                    System.out.println("Insufficient balance");
                }else{
                    Thread.sleep(200);
                    balance = balance - amount;
                    System.out.println("Withdraw successful.");
                }
            }finally {
                lock.unlock();
            }
        }else{
            System.out.println( Thread.currentThread().getName() + " failed to get lock ");
        }

    }

//    public void withdraw( int amount) throws InterruptedException {
//        lock.lock();
//        try{
//            if(balance < amount ){
//                System.out.println("Insufficient balance");
//            }else{
//                Thread.sleep(1000);
//                balance = balance - amount;
//                System.out.println("Withdraw successful.");
//            }
//        }finally {
//            lock.unlock();
//        }
//    }
}

class MyLock implements  Lock{

    @Override
    public void lock() {

    }

    @Override
    public void lockInterruptibly() throws InterruptedException {

    }

    @Override
    public boolean tryLock() {
        return false;
    }

    @Override
    public boolean tryLock(long time, TimeUnit unit) throws InterruptedException {
        return false;
    }

    @Override
    public void unlock() {

    }

    @Override
    public Condition newCondition() {
        return null;
    }
}

