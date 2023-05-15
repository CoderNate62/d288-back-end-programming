// CheckoutServiceImpl.java
package com.example.services;

import com.example.dao.CartItemRepository;
import com.example.dao.CartRepository;
import com.example.dao.CustomerRepository;
import com.example.entities.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Set;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    @Autowired
    public CheckoutServiceImpl(CustomerRepository customerRepository, CartRepository cartRepository, CartItemRepository cartItemRepository) {
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
    }

    public void addToCart(Cart cart, Vacation vacation, Set<Excursion> excursions) {
        CartItem cartItem = new CartItem();
        cartItem.setVacation(vacation);
        cartItem.setExcursions(excursions);
        cart.getCartItems().add(cartItem);
        cartRepository.save(cart);
        cartItemRepository.save(cartItem);
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        System.out.println("placeOrder method called");

        // 1. Retrieve the order info from dto
        Cart cart = purchase.getCart();

        // 2. Generate order tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        // Log the order tracking number
        System.out.println("Generated order tracking number: " + orderTrackingNumber);

        // Calculate package price based on the price of Vacation and Excursions in each CartItem
        BigDecimal package_price = BigDecimal.ZERO;
        for (CartItem item : cart.getCartItems()) {
            package_price = package_price.add(item.getVacation().getTravel_price());
            for (Excursion excursion : item.getExcursions()) {
                package_price = package_price.add(excursion.getExcursion_price());
            }
        }
        cart.setPackagePrice(package_price);


        // 3. Save the order
        cartRepository.save(cart);

        // 4. Return a response
        PurchaseResponse response = new PurchaseResponse(orderTrackingNumber);

        // Log the response
        System.out.println("Response: " + response);

        return response;
    }

    // Generate a random UUID for tracking number
    private String generateOrderTrackingNumber() {
        return java.util.UUID.randomUUID().toString();
    }
}
