package com.app.ecommerce.dto;

import java.math.BigDecimal;

import com.app.enums.ProductCategory;

import lombok.Data;

@Data
public class ProductRequest {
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
}
