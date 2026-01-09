package com.ecommerce.service;

import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    
    private final ProductRepository productRepository;
    
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    public List<Product> getAllActiveProducts() {
        return productRepository.findByActiveTrue();
    }
    
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }
    
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryIdAndActiveTrue(categoryId);
    }
    
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCaseAndActiveTrue(keyword);
    }
    
    public List<Product> filterAndSortProducts(Long categoryId, String sortBy) {
        List<Product> products;
        
        if (categoryId != null && categoryId > 0) {
            products = productRepository.findByCategoryIdAndActiveTrue(categoryId);
        } else {
            products = productRepository.findByActiveTrue();
        }
        
        if ("price_asc".equals(sortBy)) {
            products.sort((p1, p2) -> p1.getPrice().compareTo(p2.getPrice()));
        } else if ("price_desc".equals(sortBy)) {
            products.sort((p1, p2) -> p2.getPrice().compareTo(p1.getPrice()));
        } else if ("name_asc".equals(sortBy)) {
            products.sort((p1, p2) -> p1.getName().compareTo(p2.getName()));
        } else if ("name_desc".equals(sortBy)) {
            products.sort((p1, p2) -> p2.getName().compareTo(p1.getName()));
        }
        
        return products;
    }
    
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        if (product != null) {
            product.setActive(false);
            productRepository.save(product);
        }
    }
}
