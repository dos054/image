package com.du.datasettest.repository;

import com.du.datasettest.entity.ShopProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShopProductRepository extends JpaRepository<ShopProduct, Long> {
    
    // ID 목록으로 조회
    List<ShopProduct> findByIdIn(List<Long> ids);
}
