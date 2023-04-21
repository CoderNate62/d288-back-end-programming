// CheckoutService.java
package com.example.services;

import com.example.entities.Customer;
import com.example.entities.Cart;
import com.example.entities.CartItem;

public interface CheckoutService {
    PurchaseResponse placeOrder(Purchase purchase);
}