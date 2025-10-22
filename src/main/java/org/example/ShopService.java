package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ShopService {

    private ProductRepo productRepo;
    private OrderRepo repo;

    public ShopService(ProductRepo productRepo, OrderRepo repo) {
        this.productRepo = productRepo;
        this.repo = repo;
    }

    public Order placeOrder(List<String> productIds){
        List<Product> orderedProducts = new ArrayList<>();
        for (String productId : productIds) {
            Product temp = productRepo.getProductById(productId);
            if (temp == null) {
                System.out.println("Product with id " + productId + " not found");
                return null;
            }
            orderedProducts.add(temp);
        }
        Order newOrder = new Order(UUID.randomUUID().toString(),
                orderedProducts);
        repo.addOrder(newOrder);
        return newOrder;
    }
}
