package lld.concurrency.basics.demo;

public class MyTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Runnable task running on " + Thread.currentThread().getName());
    }
}
