package com.E_commerce.ShopEase.service;

import com.E_commerce.ShopEase.dto.CartDto;
import com.E_commerce.ShopEase.model.Cart;
import com.E_commerce.ShopEase.model.Product;
import com.E_commerce.ShopEase.model.User;
import com.E_commerce.ShopEase.repository.CartRepo;
import com.E_commerce.ShopEase.repository.ProductRepo;
import com.E_commerce.ShopEase.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;

@Service
public class CartService {

    @Autowired
    CartRepo cartRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    ProductRepo productRepo;

    public Object getAllItems(Long userId) {
        return cartRepo.findById(userId);
    }

    public Cart addToCart(CartDto cartDto) {
        System.out.println("user "+ cartDto.getUserId() + "product "+ cartDto.getProductId());
        System.out.println("quantity" +cartDto.getQuantity());
        User user = userRepo.findById(cartDto.getUserId())
                .orElseThrow(()-> new RuntimeException("User not found"));

        Product product = productRepo.findById(cartDto.getProductId())
                .orElseThrow(()->new RuntimeException("Product not Found"));

        Cart cart = new Cart();

        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(cartDto.getQuantity());
        cart.setVariant(cartDto.getVariant());
        cart.setPrice_at_add_time(product.getPrice());
        cart.setStatus("active");
        cart.setCreated_at(LocalDateTime.now());
        cart.setUpdated_at(LocalDateTime.now());

        return cartRepo.save(cart);

    }

    public Cart updateCartItemById(Long itemId, CartDto cartDto) {
        Cart cart = cartRepo.findById(itemId)
                .orElseThrow(()->new RuntimeException("Item Not Found"));

       cart.setVariant(cartDto.getVariant());
       cart.setQuantity(cartDto.getQuantity());
       return cart;
    }

    public void deleteItemById(Long itemId) {
        cartRepo.deleteById(itemId);

    }
}
