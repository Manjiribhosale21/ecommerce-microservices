package com.E_commerce_System.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.E_commerce_System.Service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

//    @PostMapping("/place")
//    public ResponseEntity<String> placeOrder(@RequestParam Long cartId) {
//        return ResponseEntity.ok(orderService.placeOrder(cartId));
//    }
    //after using microservices
    
    @PostMapping("/place")
    public String placeOrder(
            @RequestParam Long orderId,
            @RequestParam double amount) {

        return orderService.placeOrder(orderId, amount);
    }

}