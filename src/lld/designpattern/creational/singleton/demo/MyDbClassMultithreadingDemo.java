package lld.designpattern.creational.singleton.demo;

import lld.designpattern.creational.singleton.MyDbClass;

// Client — assembles and uses the pattern
public class MyDbClassMultithreadingDemo {
    public static void main(String[] args) {
        Runnable task1 = () -> {
            MyDbClass.getInstance_synchronizedKeyword();
        };


        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task1);
        thread1.start();
        thread2.start();
    }
}
