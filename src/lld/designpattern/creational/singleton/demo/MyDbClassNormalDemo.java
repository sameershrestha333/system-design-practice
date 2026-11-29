package lld.designpattern.creational.singleton.demo;

import lld.designpattern.creational.singleton.MyDbClass;

// Client — assembles and uses the pattern
public class MyDbClassNormalDemo {
    public static void main(String[] args) {
        MyDbClass myDbClass1 = MyDbClass.getInstance_normal_thread_unsafe();
        MyDbClass myDbClass2 = MyDbClass.getInstance_normal_thread_unsafe();

        System.out.println(myDbClass1);
        System.out.println(myDbClass2);
        System.out.println(myDbClass1 == myDbClass2);
    }
}
