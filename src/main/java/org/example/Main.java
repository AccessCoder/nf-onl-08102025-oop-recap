package org.example;

import java.util.List;

public class Main {


    public static void main(String[] args) {
        Product p1 = new Product("1", "Apfel");
        Product p2 = new Product("2", "Banane");
        Product p3 = new Product("3", "Ananas");

        ProductRepo pRepo = new ProductRepo();
        pRepo.addProduct(p1);
        pRepo.addProduct(p2);
        pRepo.addProduct(p3);

        OrderMapRepo orderMapRepo = new OrderMapRepo();
        ShopService service = new ShopService(pRepo, orderMapRepo);

        System.out.println(service.placeOrder(List.of("2", "2", "3")));
    }
}