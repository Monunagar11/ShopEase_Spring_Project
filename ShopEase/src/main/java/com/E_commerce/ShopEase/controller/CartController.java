package com.E_commerce.ShopEase.controller;

import com.E_commerce.ShopEase.dto.CartDto;
import com.E_commerce.ShopEase.model.Cart;
import com.E_commerce.ShopEase.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/cart")
public class CartController {

    @Autowired
    CartService cartService;


    @GetMapping("/user/{userId}")
    public ResponseEntity<Object> getAllItems(@PathVariable Long userId){
        return ResponseEntity.ok(cartService.getAllItems(userId));
    }

    @PostMapping("/add")
    public ResponseEntity<Cart> addToCart(@RequestBody CartDto cartDto){
        return ResponseEntity.ok(cartService.addToCart(cartDto));
    }

    @PutMapping("/update/{itemId}")
    public ResponseEntity<Cart> updateCartItem(@PathVariable Long itemId,@RequestBody CartDto cartDto){
       Cart updatedCart = cartService.updateCartItemById(itemId,cartDto);
       return ResponseEntity.ok(updatedCart);
    }

    @DeleteMapping("delete/{itemId}")
    public ResponseEntity<Void> deleteItemById(@PathVariable Long itemId){
        cartService.deleteItemById(itemId);
        return ResponseEntity.noContent().build();
    }

}
