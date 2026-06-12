package com.epam.ecommerce.cart.service;

import com.epam.ecommerce.cart.model.Cart;
import com.epam.ecommerce.order.model.Order;
import com.epam.ecommerce.order.model.OrderItem;
import com.epam.ecommerce.order.service.OrderService;
import com.epam.ecommerce.product.model.Product;
import com.epam.ecommerce.user.model.User;

import java.util.*;

public class CartService {
    private final Map<Integer,Cart> userCarts=new HashMap<>();

public Cart getCart(User user){
    return userCarts.computeIfAbsent(user.getId(),id->new Cart(user));
}

public void addToCart(User user,Product product,int quantity){
    if (product.getProductStock() < quantity) {
        throw new IllegalArgumentException("Not enough stock available");
    }

    Cart cart=getCart(user);
    cart.addProduct(product,quantity);
}

public void updateCart(User user,Product product,int quantity){
    Cart cart=getCart(user);
    if(cart.isEmpty()){
        throw new IllegalStateException("Cart is empty");
    }
    cart.updateQuantity(product,quantity);

}

public void checkout(User user, OrderService orderService){
    Cart cart=getCart(user);
    List<OrderItem> orderItems = new ArrayList<>();

    if(cart.isEmpty()){
        throw new IllegalStateException("Cart is empty");
    }


    // Validate stock again before checkout
    for(Map.Entry<Product,Integer> entry:cart.getItems().entrySet()){
        Product product=entry.getKey();
        int quantity=entry.getValue();

        if(product.getProductStock()<quantity){
            throw new IllegalStateException(
                "Insufficient stock for product: " + product.getProductName());
        }

    }

    // Reduce stock
    for (Map.Entry<Product, Integer> entry : cart.getItems().entrySet()) {
        Product product = entry.getKey();
        int quantity = entry.getValue();

        orderItems.add(
                new OrderItem(
                        product.getProductName(),
                        product.getProductPrice(),
                        quantity
                )
        );

        product.setProductStock(product.getProductStock() - quantity);
    }


     double total= cart.calculateTotal();
     orderService.createOrder(user,orderItems,total);

    cart.clear();

}

}
