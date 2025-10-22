package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderMapRepo implements OrderRepo{

    private Map<String, Order> orders = new HashMap<>();


    @Override
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public Order getOrderById(String id) {
        return orders.get(id);
    }

    @Override
    public void addOrder(Order order) {
        orders.put(order.id() ,order);
    }

    @Override
    public void removeOrderById(String id) {
        orders.remove(id);
    }
}
