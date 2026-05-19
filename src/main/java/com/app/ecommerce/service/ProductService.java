package com.app.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.app.ecommerce.dto.ProductRequest;
import com.app.ecommerce.dto.ProductResponse;
import com.app.ecommerce.entity.Product;
import com.app.ecommerce.exception.DuplicateResourceException;
import com.app.ecommerce.exception.ResourceNotFoundException;
import com.app.ecommerce.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Fetch all products
    public List<ProductResponse> fetchAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductResponse::fromEntity)
                .toList();
    }

    // Create product
    public ProductResponse createProduct(ProductRequest request) {

        // Check duplicate SKU
        if (productRepository.existsBySku(request.getSku())) {
            throw new DuplicateResourceException("Product with SKU already exists");
        }

        Product product = new Product();

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setSku(request.getSku());
        product.setCategory(request.getCategory());
        product.setSubCategory(request.getSubCategory());
        product.setBrand(request.getBrand());
        product.setArtisanName(request.getArtisanName());
        product.setOriginState(request.getOriginState());
        product.setMaterial(request.getMaterial());
        product.setDimensions(request.getDimensions());
        product.setWeightInKg(request.getWeightInKg());
        product.setHandmade(request.getHandmade());
        product.setFestivalTag(request.getFestivalTag());
        product.setImageUrl(request.getImageUrl());

        Product savedProduct = productRepository.save(product);

        return ProductResponse.fromEntity(savedProduct);
    }

    // Fetch product by id
    public ProductResponse fetchProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + id));

        return ProductResponse.fromEntity(product);
    }

    // Update product
    public ProductResponse updateProduct(Long id, ProductRequest request) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + id));

        // Check duplicate SKU during update
        if (!existingProduct.getSku().equals(request.getSku())
                && productRepository.existsBySku(request.getSku())) {

            throw new DuplicateResourceException(
                    "Product with SKU already exists");
        }

        existingProduct.setName(request.getName());
        existingProduct.setDescription(request.getDescription());
        existingProduct.setPrice(request.getPrice());
        existingProduct.setStockQuantity(request.getStockQuantity());
        existingProduct.setSku(request.getSku());
        existingProduct.setCategory(request.getCategory());
        existingProduct.setSubCategory(request.getSubCategory());
        existingProduct.setBrand(request.getBrand());
        existingProduct.setArtisanName(request.getArtisanName());
        existingProduct.setOriginState(request.getOriginState());
        existingProduct.setMaterial(request.getMaterial());
        existingProduct.setDimensions(request.getDimensions());
        existingProduct.setWeightInKg(request.getWeightInKg());
        existingProduct.setHandmade(request.getHandmade());
        existingProduct.setFestivalTag(request.getFestivalTag());
        existingProduct.setImageUrl(request.getImageUrl());

        Product updatedProduct = productRepository.save(existingProduct);

        return ProductResponse.fromEntity(updatedProduct);
    }

    // Delete product
    public void deleteProduct(Long id) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + id));

        productRepository.delete(existingProduct);
    }
}