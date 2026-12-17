package com.pluralsight.northwind_traders_springboot.service;

import com.pluralsight.northwind_traders_springboot.model.Product;
import com.pluralsight.northwind_traders_springboot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final DiscountService discountService;
    public ProductService(ProductRepository productRepository, DiscountService discountService) {
        this.productRepository = productRepository;
        this.discountService = discountService;
        System.out.println("ProductService is using the " +discountService.getName() + " discount (" + discountService.getPercentage() + "%)");
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product update) {
        Product old = getProductById(id).orElseThrow(); //TODO: add proper exception
        old.setName(update.getName());
        old.setCategory(update.getCategory());
        old.setPrice(update.getPrice());
        return productRepository.save(old);
    }
    
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
