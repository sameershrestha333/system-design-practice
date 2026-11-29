package lld.designpattern.creational.singleton.demo;

import lld.designpattern.creational.singleton.MyDbClassBillPugh;

// Client — assembles and uses the pattern
public class MyDbClassBillPughDemo {
    public static void main(String[] args) {
        MyDbClassBillPugh myDbClass1 = MyDbClassBillPugh.getInstance();
        MyDbClassBillPugh myDbClass2 = MyDbClassBillPugh.getInstance();

        System.out.println(myDbClass1);
        System.out.println(myDbClass2);
        System.out.println(myDbClass1 == myDbClass2);
    }
}
