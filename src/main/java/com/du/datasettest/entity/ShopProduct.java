package com.du.datasettest.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "shop_products")
@Data
public class ShopProduct {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "price", nullable = false)
    private BigDecimal price;
    
    @Column(name = "quantity_sold", nullable = false)
    private Integer quantitySold;
    
    @Column(name = "review_count", nullable = false)
    private Integer reviewCount;
    
    @Column(name = "rating", nullable = false)
    private BigDecimal rating;
}
