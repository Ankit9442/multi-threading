package org.example;

public class Demo07 {
    public static void main(String[] args) throws InterruptedException {
        // Daemon Thread
        Thread daemonThread = new Thread(()->{
            while(true){
                System.out.println( Thread.currentThread().getName() + " : running...");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        daemonThread.setName("Daemon Thread");
        daemonThread.setDaemon(true);
        daemonThread.start();
        Thread.sleep(5000);

        System.out.println("Main thread completed");
    }
}
