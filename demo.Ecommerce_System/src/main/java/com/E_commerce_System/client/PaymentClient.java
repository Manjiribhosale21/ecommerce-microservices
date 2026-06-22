package com.E_commerce_System.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
//
import com.E_commerce_System.Dtos.PaymentResponse;

@FeignClient(name = "PAYMENT")
public interface PaymentClient {

    @PostMapping("/payment/pay")
    PaymentResponse makePayment(
            @RequestParam Long orderId,
            @RequestParam double amount
    );
}


