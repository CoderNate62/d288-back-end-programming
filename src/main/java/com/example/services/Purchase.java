// Purchase.java
package com.example.services;

import com.example.entities.Customer;
import com.example.entities.Cart;
import com.example.entities.CartItem;

import java.util.Set;

public class Purchase {


    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;

    // getters and setters

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(Set<CartItem> cartItems) {
        this.cartItems = cartItems;
    }
}