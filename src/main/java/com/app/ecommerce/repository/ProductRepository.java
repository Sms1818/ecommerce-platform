package com.app.ecommerce.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.ecommerce.entity.Product;
import com.app.enums.ProductCategory;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    List<Product> findByCategory(ProductCategory category);

    List<Product> findByBrand(String brand);

    List<Product> findByArtisanName(String artisanName);

    List<Product> findByOriginState(String originState);

    List<Product> findByHandmadeTrue();

    List<Product> findByActiveTrue();
}
