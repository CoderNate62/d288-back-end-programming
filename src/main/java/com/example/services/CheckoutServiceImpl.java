// CheckoutServiceImpl.java
package com.example.services;

import com.example.dao.CartRepository;
import com.example.dao.CustomerRepository;
import com.example.entities.Cart;
import com.example.entities.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;

    @Autowired
    public CheckoutServiceImpl(CustomerRepository customerRepository, CartRepository cartRepository) {
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        // 1. Retrieve the order info from dto
        Cart cart = purchase.getCart();

        // 2. Generate order tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        // 3. Save the order
        cartRepository.save(cart);

        // 4. Return a response
        return new PurchaseResponse(orderTrackingNumber);
    }

    // Generate a random UUID for tracking number
    private String generateOrderTrackingNumber() {
        return java.util.UUID.randomUUID().toString();
    }
}
