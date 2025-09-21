package com.E_commerce.ShopEase.service;

import com.E_commerce.ShopEase.dto.OrderItemsDto;
import com.E_commerce.ShopEase.dto.OrdersDto;
import com.E_commerce.ShopEase.model.OrderItem;
import com.E_commerce.ShopEase.model.Orders;
import com.E_commerce.ShopEase.model.Product;
import com.E_commerce.ShopEase.model.User;
import com.E_commerce.ShopEase.repository.OrderItemRepo;
import com.E_commerce.ShopEase.repository.OrdersRepo;
import com.E_commerce.ShopEase.repository.ProductRepo;
import com.E_commerce.ShopEase.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrdersService {



    @Autowired
    OrdersRepo ordersRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    ProductRepo productRepo;

    @Autowired
    OrderItemRepo orderItemRepo;

    public List<Orders> getAllOrders() {
        return ordersRepo.findAll();
    }


    public String placeOrder(OrdersDto ordersDto) {
        System.out.println(ordersDto.getUserId());
        System.out.println(ordersDto.getOrderItem());
        System.out.println(ordersDto.getShippingAddress());

        User user = userRepo.findById(ordersDto.getUserId())
                .orElseThrow(()->new RuntimeException("User not found"));

        Orders newOrders = new Orders();
        newOrders.setUser(user);
        newOrders.setShippingAddress(ordersDto.getShippingAddress());
        newOrders.setCreatedAt(LocalDateTime.now());
        newOrders.setUpdatedAt(LocalDateTime.now());

        double totalPrice = 0.0;
        List<OrderItem> orderList = new ArrayList<>();

        for(OrderItem orderitem : ordersDto.getOrderItem()){
            Product pro = productRepo.findById(orderitem.getProduct().getId())
                    .orElseThrow(()->new RuntimeException("Product not found"));

            orderitem.setProduct(pro);
            orderitem.setPriceAtPurchase(orderitem.getPriceAtPurchase());
            orderitem.setQuantity(orderitem.getQuantity());
            orderitem.setVariant(orderitem.getVariant());

            totalPrice += orderitem.getPriceAtPurchase() * orderitem.getQuantity();
            newOrders.setItems(orderList);
        }

        newOrders.setTotalAmount(totalPrice);
        newOrders = ordersRepo.save(newOrders);

        for(OrderItem orderItem : orderList){
            orderItem.setOrders(newOrders);
        }

        orderItemRepo.saveAll(orderList);
        return "order saved";

    }


}