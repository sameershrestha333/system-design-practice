package lld.designpattern.structural.proxy.demo;

import lld.designpattern.structural.proxy.ProductService;
import lld.designpattern.structural.proxy.ProductServiceImp;

public class ProductServiceWithoutCacheDemo {
    public static void main(String[] args) {
        ProductService productService = new ProductServiceImp();

        for (int i = 1; i < 10; i++) {
            productService.getProduct("255555");
        }
    }
}
