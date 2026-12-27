package lld.concurrency.basics;

public class MyTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Runnable task running on " + Thread.currentThread().getName());
    }
}
