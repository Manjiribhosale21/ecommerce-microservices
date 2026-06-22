package com.E_commerce_System.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.E_commerce_System.Dtos.CartItemDto;
import com.E_commerce_System.Entity.Cart;
import com.E_commerce_System.Repository.CartRepository;
import com.E_commerce_System.Service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;
    
    @Autowired
    private CartRepository cartRepository;
    
    @PostMapping
    public ResponseEntity<Cart> createCart() {
        Cart cart = cartRepository.save(new Cart());
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addToCart(
            @RequestParam Long cartId,
            @RequestParam Long productId,
            @RequestParam int qty) {

        return ResponseEntity.ok(
                cartService.addToCart(cartId, productId, qty)
        );
    }
    
    @GetMapping("/{cartId}")
    public ResponseEntity<List<CartItemDto>> viewCart(
            @PathVariable Long cartId) {

        return ResponseEntity.ok(
                cartService.viewCart(cartId));
    }
    
    
    @DeleteMapping("/remove")
    public ResponseEntity<String> removeFromCart(
            @RequestParam Long cartId,
            @RequestParam Long productId) {

        return ResponseEntity.ok(
                cartService.removeFromCart(cartId, productId)
        );
    }
    
    @PutMapping("/update")
    public ResponseEntity<String> updateQuantity(
            @RequestParam Long cartId,
            @RequestParam Long productId,
            @RequestParam int qty) {

        return ResponseEntity.ok(
                cartService.updateQuantity(cartId, productId, qty)
        );
    }
    @GetMapping("/total/{cartId}")
    public ResponseEntity<Map<String, Double>> getTotal(
            @PathVariable Long cartId) {

        double total = cartService.calculateTotal(cartId);

        return ResponseEntity.ok(Map.of("totalAmount", total));
    }

}