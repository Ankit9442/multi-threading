package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Demo01 {
    public static void main(String[] args) {

        // Default thread in java is main that the JVM starts executing
        Thread currentThread = Thread.currentThread();
        System.out.println("Current Thread Name : " + currentThread.getName());
        System.out.println("Current Thread ID : " + currentThread.threadId());
        System.out.println("Current Thread State : " + currentThread.getState());

    }
}