package com.example.controllers;

import com.example.entities.Cart;
import com.example.entities.CartItem;
import com.example.services.CheckoutService;
import com.example.services.Purchase;
import com.example.services.PurchaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Set;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    @Autowired
    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping("/purchase")
    public ResponseEntity<PurchaseResponse> placeOrder(@RequestBody Purchase purchase) {
        // Extract the Cart and CartItem Set from the Purchase object
        Cart cart = purchase.getCart();
        Set<CartItem> cartItems = purchase.getCartItems();

        // Link each CartItem with the Cart
        for (CartItem cartItem : cartItems) {
            cartItem.setCart(cart);
        }

        // Link the Cart with its CartItems
        cart.setCartItems(cartItems);

        PurchaseResponse purchaseResponse = checkoutService.placeOrder(purchase);
        return new ResponseEntity<>(purchaseResponse, HttpStatus.CREATED);
    }
}