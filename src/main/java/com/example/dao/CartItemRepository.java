package com.example.dao;

import com.example.entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}