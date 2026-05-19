package com.app.ecommerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.app.ecommerce.entity.Product;
import com.app.enums.ProductCategory;

import lombok.Data;

@Data
public class ProductResponse {
    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private Integer stockQuantity;

    private String sku;

    private ProductCategory category;

    private String subCategory;

    private String brand;

    private String artisanName;

    private String originState;

    private String material;

    private String dimensions;

    private Double weightInKg;

    private Boolean handmade;

    private String festivalTag;

    private String imageUrl;

    private Boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public static ProductResponse fromEntity(Product product) {
        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStockQuantity(product.getStockQuantity());
        response.setSku(product.getSku());
        response.setCategory(product.getCategory());
        response.setSubCategory(product.getSubCategory());
        response.setBrand(product.getBrand());
        response.setArtisanName(product.getArtisanName());
        response.setOriginState(product.getOriginState());
        response.setMaterial(product.getMaterial());
        response.setDimensions(product.getDimensions());
        response.setWeightInKg(product.getWeightInKg());
        response.setHandmade(product.getHandmade());
        response.setFestivalTag(product.getFestivalTag());
        response.setImageUrl(product.getImageUrl());
        response.setActive(product.getActive());
        response.setCreatedAt(product.getCreatedAt());
        response.setUpdatedAt(product.getUpdatedAt());

        return response;
    }

}
