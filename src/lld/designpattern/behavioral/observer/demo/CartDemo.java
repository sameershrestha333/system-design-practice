package lld.designpattern.behavioral.observer.demo;

import lld.designpattern.behavioral.observer.CardReader;
import lld.designpattern.behavioral.observer.Cart;
import lld.designpattern.behavioral.observer.KioskUI;
import lld.entity.Product;

import java.math.BigDecimal;

// Observer interview example. Notify subscribed components when the cart total changes.
public class CartDemo {
    public static void main(String[] args) {
        System.out.println("Both observers stay subscribed");
        demoSubscribedObservers();

        System.out.println("***************************************************************");

        System.out.println("Card reader unsubscribes after the first item");
        demoUnsubscribe();
    }

    private static void demoSubscribedObservers() {
        var cart = new Cart();
        cart.subscribe(new KioskUI());
        cart.subscribe(new CardReader());

        cart.addProduct(new Product("Coke", new BigDecimal("4")));
        cart.addProduct(new Product("Chips", new BigDecimal("3")));
    }

    private static void demoUnsubscribe() {
        var cart = new Cart();
        var reader = new CardReader();
        cart.subscribe(new KioskUI());
        cart.subscribe(reader);

        cart.addProduct(new Product("Coke", new BigDecimal("4")));
        cart.unsubscribe(reader);
        cart.addProduct(new Product("Chips", new BigDecimal("3")));
    }
}
