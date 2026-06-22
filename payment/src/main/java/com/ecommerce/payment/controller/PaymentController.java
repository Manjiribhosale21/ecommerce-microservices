package com.ecommerce.payment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.payment.entity.Payment;
import com.ecommerce.payment.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private Environment environment;
    
    @PostMapping("/pay")
    public Payment makePayment(
            @RequestParam Long orderId,
            @RequestParam double amount) {
    	System.out.println("✅ Payment Service API HIT!");
    	
//    	System.out.println("✅ Payment from 8082");
   	System.out.println("✅ Payment from:"+environment.getProperty("server.port"));

        return paymentService.processPayment(orderId, amount);
    }
}

