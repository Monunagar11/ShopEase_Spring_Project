package com.E_commerce.ShopEase.controller;

import com.E_commerce.ShopEase.dto.OrdersDto;
import com.E_commerce.ShopEase.model.Cart;
import com.E_commerce.ShopEase.model.Orders;
import com.E_commerce.ShopEase.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/orders")
public class OrdersController {

    @Autowired
    OrdersService ordersService;

    @GetMapping
    public ResponseEntity<List<Orders>> getAllOrders(){
        return ResponseEntity.ok(ordersService.getAllOrders());
    }

    @PostMapping("/place")
    public ResponseEntity<String> placeOrder(@RequestBody OrdersDto ordersDto){
        return ResponseEntity.ok(ordersService.placeOrder(ordersDto));
    }
}
