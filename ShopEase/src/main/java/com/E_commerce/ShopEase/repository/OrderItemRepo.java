package com.E_commerce.ShopEase.repository;

import com.E_commerce.ShopEase.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepo extends JpaRepository<OrderItem, Long> {

}
