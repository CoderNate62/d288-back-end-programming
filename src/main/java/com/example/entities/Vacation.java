package com.example.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

@Entity
public class Vacation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vacation_title;

    private String description;

    private BigDecimal travel_price;

    private String image_URL;

    private Date create_date;

    private Date last_update;

    @OneToMany(mappedBy = "vacation")
    private Set<Excursion> excursions;

    // getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVacationTitle() {
        return vacation_title;
    }

    public void setVacationTitle(String vacation_title) {
        this.vacation_title = vacation_title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getTravelPrice() {
        return travel_price;
    }

    public void setTravelPrice(BigDecimal travel_price) {
        this.travel_price = travel_price;
    }

    public String getImageUrl() {
        return image_URL;
    }

    public void setImageUrl(String image_URL) {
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

    public Set<Excursion> getExcursions() {
        return excursions;
    }

    public void setExcursions(Set<Excursion> excursions) {
        this.excursions = excursions;
    }

}