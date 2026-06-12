package com.epam.ecommerce.cart.model;

import com.epam.ecommerce.product.model.Product;
import com.epam.ecommerce.user.model.User;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private final User user;
    private final Map<Product,Integer> items=new HashMap<>();

    public Cart(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public Map<Product,Integer> getItems(){
        return Collections.unmodifiableMap(items);
    }

    public void addProduct(Product product, int quantity){
        if(quantity<=0){
            throw new IllegalArgumentException("Quantity should be greater than zero.");
        }
        items.merge(product,quantity,Integer::sum);
    }


   public void updateQuantity(Product product, int quantity) {
        if (quantity <= 0) {
            items.remove(product);
        } else {
            items.put(product, quantity);
        }
    }

    public void removeProduct(Product product){
           items.remove(product);
    }




    public double calculateTotal(){
       return items.entrySet().stream()
                .mapToDouble(e->e.getKey().getProductPrice()*e.getValue())
                .sum();
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

}
