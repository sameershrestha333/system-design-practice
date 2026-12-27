package lld.concurrency.basics;

public class MyThread extends Thread {

    @Override
    public void run() {
        System.out.println("Task running on : " + Thread.currentThread().getName());
    }
}
