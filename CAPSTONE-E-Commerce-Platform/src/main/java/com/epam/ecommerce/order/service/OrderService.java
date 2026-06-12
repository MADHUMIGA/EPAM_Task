package com.epam.ecommerce.order.service;

import com.epam.ecommerce.order.model.Order;
import com.epam.ecommerce.order.model.OrderItem;
import com.epam.ecommerce.user.model.User;

import java.util.*;

public class OrderService {
    private final List<Order> orders=new ArrayList<>();
    private int idCounter =1;


    public void createOrder(User user, List<OrderItem> items, double total){
        validateOrder(user, items);
        orders.add(new Order(idCounter++,user,items,total));
    }

    public List<Order> getOrdersByUser(User user) {
        return orders.stream()
                .filter(order -> order.getUser().getId() == user.getId())
                .toList();
    }

    private void validateOrder(User user, List<OrderItem> items){
        if(user==null){
            throw new IllegalArgumentException("User cannot be null");
        }

        if(items ==null || items.isEmpty()){
            throw new IllegalArgumentException("Order must contain at least one product");
        }
    }

}
