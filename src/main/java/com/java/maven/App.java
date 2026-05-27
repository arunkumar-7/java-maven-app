package com.java.maven;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {


        Product product1 = Product.builder()
                .id(1)
                .name("Dell laptop")
                .maxRetailPrice(50000)
                .category("Laptop")
                .company("Dell")
                .stockAvailability(StockAvailability.AVAILABLE)
                .build();

        Product product2 = Product.builder()
                .id(2)
                .name("Google Pixel 9a")
                .maxRetailPrice(38000)
                .category("Mobile")
                .company("Google")
               .build();
        System.out.println(product1);
        System.out.println(product2);

    }
}
