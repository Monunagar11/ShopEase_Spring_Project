package com.E_commerce.ShopEase.service;

import com.E_commerce.ShopEase.model.Product;
import com.E_commerce.ShopEase.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    public List<Product> getAllProducts(){
        return productRepo.findAll();
    }

    public Product addProduct(Product product){
        return productRepo.save(product);
    }

    public Product getProductById(Long id) {
        return productRepo.findById(id)
                .orElseThrow(()->new RuntimeException("product not found with id" +id));
    }

    public Product updateProduct(Product product){
        return productRepo.save(product);
    }

    public List<Product> getProductByCategory(String category) {
        return productRepo.findProductByCategory(category);
    }

    public void deleteProductById(Long id) {
        productRepo.deleteAllById(Collections.singleton(id));
    }
}
