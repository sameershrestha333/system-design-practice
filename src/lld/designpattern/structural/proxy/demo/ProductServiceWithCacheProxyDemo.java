package lld.designpattern.structural.proxy.demo;

import lld.designpattern.structural.proxy.ProductService;
import lld.designpattern.structural.proxy.ProductServiceImp;
import lld.designpattern.structural.proxy.ProductServiceProxy;

// Proxy interview example. Serve product data from the cache or delegate to the real service.
public class ProductServiceWithCacheProxyDemo {
    public static void main(String[] args) {
        ProductService productService = new ProductServiceProxy(new ProductServiceImp());

        for (int i = 1; i < 10; i++) {
            productService.getProduct("255555");
        }
    }
}
