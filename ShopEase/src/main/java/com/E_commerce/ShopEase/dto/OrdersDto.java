package com.E_commerce.ShopEase.dto;

import com.E_commerce.ShopEase.model.OrderItem;

import java.util.List;

public class OrdersDto {


    private Long userId;
    private List<OrderItem> orderItem;
    private String shippingAddress;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<OrderItem> getOrderItem() {
        return orderItem;
    }

    public void setOrderItem(List<OrderItem> orderItem) {
        this.orderItem = orderItem;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }
}
