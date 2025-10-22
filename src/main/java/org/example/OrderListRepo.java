package org.example;

import java.util.ArrayList;
import java.util.List;

public class OrderListRepo implements OrderRepo{

    private List<Order> orders = new ArrayList<>();

    @Override
    public List<Order> getAllOrders() {
        return orders;
    }

    @Override
    public Order getOrderById(String id) {
        for (Order order : orders) {
            if (order.id().equals(id)) {
                return order;
            }
        }
        return null;
    }

    @Override
    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public void removeOrderById(String id) {
        for (Order order : orders) {
            if (order.id().equals(id)) {
                orders.remove(order);
            }
        }
    }
}
