package lld.designpattern.behavioral.observer.demo;

import lld.designpattern.behavioral.observer.CardReader;
import lld.designpattern.behavioral.observer.Cart;
import lld.designpattern.behavioral.observer.KioskUI;

import lld.entity.Product;

import java.math.BigDecimal;

// Observer interview example. Notify subscribed components when the cart total changes.
public class CartDemo {
    public static void main(String[] args) {
        Cart cart = new Cart();

        cart.subscribe(new KioskUI());
        cart.subscribe(new CardReader());

        Product coke = new Product("Coke", new BigDecimal(4));
        cart.addProduct(coke);


        Product chip = new Product("chip", new BigDecimal(3));
        cart.addProduct(chip);


    }
}
