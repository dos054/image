package com.du.datasettest.controller;

import com.du.datasettest.dto.ShopProductDTO;
import com.du.datasettest.entity.ShopProduct;
import com.du.datasettest.repository.ShopProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

@Controller
public class ShopProductController {
    
    @Autowired
    private ShopProductRepository shopProductRepository;
    
    // 메인 페이지 - 모든 상품 목록 표시
    @GetMapping("/")
    public String index(Model model) {
        List<ShopProduct> allProducts = shopProductRepository.findAll();
        model.addAttribute("products", allProducts);
        return "index";
    }
    
    // 선택된 상품들의 통계 페이지
    @PostMapping("/statistics")
    public String showStatistics(@RequestParam("productIds") List<Long> productIds, Model model) {
        
        // 선택된 제품들 조회
        List<ShopProduct> selectedProducts = shopProductRepository.findByIdIn(productIds);
        
        // 상품명(name)별로 그룹핑
        Map<String, List<ShopProduct>> productsByName = selectedProducts.stream()
                .collect(Collectors.groupingBy(ShopProduct::getName));
        
        // 상품명별 통계 DTO 생성
        List<ShopProductDTO> productStats = new ArrayList<>();
        for (Map.Entry<String, List<ShopProduct>> entry : productsByName.entrySet()) {
            String name = entry.getKey();
            List<ShopProduct> products = entry.getValue();
            
            // 가격 범위 (최소, 최대)
            BigDecimal minPrice = products.stream()
                    .map(ShopProduct::getPrice)
                    .min(BigDecimal::compareTo)
                    .orElse(BigDecimal.ZERO);
            
            BigDecimal maxPrice = products.stream()
                    .map(ShopProduct::getPrice)
                    .max(BigDecimal::compareTo)
                    .orElse(BigDecimal.ZERO);
            
            // 총 판매 수량
            Integer totalQuantitySold = products.stream()
                    .map(ShopProduct::getQuantitySold)
                    .mapToInt(Integer::intValue)
                    .sum();
            
            // 총 매출 (가격 × 판매수량)
            BigDecimal totalRevenue = products.stream()
                    .map(p -> p.getPrice().multiply(BigDecimal.valueOf(p.getQuantitySold())))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            // 총 리뷰 수
            Integer totalReviews = products.stream()
                    .map(ShopProduct::getReviewCount)
                    .mapToInt(Integer::intValue)
                    .sum();
            
            // 평균 별점
            BigDecimal avgRating = products.stream()
                    .map(ShopProduct::getRating)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .divide(BigDecimal.valueOf(products.size()), 1, RoundingMode.HALF_UP);
            
            productStats.add(new ShopProductDTO(
                name, minPrice, maxPrice, totalQuantitySold, 
                totalRevenue, totalReviews, avgRating
            ));
        }
        
        model.addAttribute("products", productStats);
        
        return "statistics";
    }
}
