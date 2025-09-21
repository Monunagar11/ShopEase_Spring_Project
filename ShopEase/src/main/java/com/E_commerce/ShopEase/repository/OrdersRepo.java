package com.E_commerce.ShopEase.repository;

import com.E_commerce.ShopEase.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepo extends JpaRepository<Orders, Long> {
    Orders save(Orders newOrder);
}
