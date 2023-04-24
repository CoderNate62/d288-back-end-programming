package com.example.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

@Entity
public class Excursion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String excursion_title;

    private BigDecimal excursion_price;

    private String image_URL;

    private Date create_date;

    private Date last_update;

    @ManyToOne
    @JoinColumn(name = "vacation_id")
    private Vacation vacation;

    @ManyToMany(mappedBy = "excursions")
    private Set<CartItem> cartItems;

    // getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getExcursionTitle() {
        return excursion_title;
    }

    public void setExcursionTitle(String excursion_title) {
        this.excursion_title = excursion_title;
    }

    public BigDecimal getExcursionPrice() {
        return excursion_price;
    }

    public void setExcursionPrice(BigDecimal excursion_price) {
        this.excursion_price = excursion_price;
    }

    public String getImageURL() {
        return image_URL;
    }

    public void setImageURL(String image_URL) {
        this.image_URL = image_URL;
    }

    public Date getCreateDate() {
        return create_date;
    }

    public void setCreateDate(Date create_date) {
        this.create_date = create_date;
    }

    public Date getLastUpdate() {
        return last_update;
    }

    public void setLastUpdate(Date last_update) {
        this.last_update = last_update;
    }

    public Vacation getVacation() {
        return vacation;
    }

    public void setVacation(Vacation vacation) {
        this.vacation = vacation;
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(Set<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

}