package com.jkc.entities;


import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.Instant;
import java.util.List;


@Entity
@Table(name = "products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Double price;

    private Double ratings = 0.0;

    // Images (One Product -> Many Images)
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "product_id")
    private List<Image> images;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private Integer stock = 1;

    private Integer numOfReviews = 0;

    // Reviews (One Product -> Many Reviews)
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "product_id")
    private List<Review> reviews;

    // Many products can belong to one user
//    @ManyToOne
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;

    private Instant createdAt = Instant.now();
}
