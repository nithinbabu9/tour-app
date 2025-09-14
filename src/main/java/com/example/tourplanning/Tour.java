package com.example.tourplanning;

import jakarta.persistence.*;

@Entity
@Table(name = "tours")
public class TourApp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String destination;
    private Double price;
    @Column(length = 1000)
    private String description;

    public Tour() {}

    public Tour(String destination, Double price, String description) {
        this.destination = destination;
        this.price = price;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
