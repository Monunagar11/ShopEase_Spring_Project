package com.E_commerce.ShopEase.repository;

import com.E_commerce.ShopEase.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    List<Product> findProductByCategory(String category);
}
