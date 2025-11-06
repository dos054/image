package com.du.datasettest.dto;

import java.math.BigDecimal;

public class ShopProductDTO {
    private String name;                // 상품명
    private BigDecimal minPrice;        // 최소 가격
    private BigDecimal maxPrice;        // 최대 가격
    private Integer totalQuantitySold;  // 총 판매 수량
    private BigDecimal totalRevenue;    // 총 매출
    private Integer totalReviews;       // 총 리뷰 수
    private BigDecimal avgRating;       // 평균 별점
    
    public ShopProductDTO(String name, BigDecimal minPrice, BigDecimal maxPrice, 
                         Integer totalQuantitySold, BigDecimal totalRevenue, 
                         Integer totalReviews, BigDecimal avgRating) {
        this.name = name;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.totalQuantitySold = totalQuantitySold;
        this.totalRevenue = totalRevenue;
        this.totalReviews = totalReviews;
        this.avgRating = avgRating;
    }
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public BigDecimal getMinPrice() {
        return minPrice;
    }
    
    public void setMinPrice(BigDecimal minPrice) {
        this.minPrice = minPrice;
    }
    
    public BigDecimal getMaxPrice() {
        return maxPrice;
    }
    
    public void setMaxPrice(BigDecimal maxPrice) {
        this.maxPrice = maxPrice;
    }
    
    public Integer getTotalQuantitySold() {
        return totalQuantitySold;
    }
    
    public void setTotalQuantitySold(Integer totalQuantitySold) {
        this.totalQuantitySold = totalQuantitySold;
    }
    
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public Integer getTotalReviews() {
        return totalReviews;
    }
    
    public void setTotalReviews(Integer totalReviews) {
        this.totalReviews = totalReviews;
    }
    
    public BigDecimal getAvgRating() {
        return avgRating;
    }
    
    public void setAvgRating(BigDecimal avgRating) {
        this.avgRating = avgRating;
    }
}
