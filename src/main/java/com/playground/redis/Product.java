package com.playground.redis;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product_info")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String name;

    @Column(nullable = false)
    public Double price = 0.0;

    public String description;
}
