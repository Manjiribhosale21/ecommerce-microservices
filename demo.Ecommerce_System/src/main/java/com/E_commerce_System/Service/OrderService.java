package com.E_commerce_System.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.E_commerce_System.Dtos.PaymentResponse;
import com.E_commerce_System.Entity.CartItem;
import com.E_commerce_System.Entity.OrderItem;
import com.E_commerce_System.Entity.Orders;
import com.E_commerce_System.Repository.CartItemRepository;
import com.E_commerce_System.Repository.OrderItemRepository;
import com.E_commerce_System.Repository.OrderRepository;
import com.E_commerce_System.client.PaymentClient;

@Service
public class OrderService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    public String placeOrder(Long cartId) {

        List<CartItem> cartItems = cartItemRepository.findByCartId(cartId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // ✅ Create Order
        Orders order = new Orders();
        order.setOrderDate(LocalDateTime.now());

        double total = 0;

        for (CartItem item : cartItems) {
            total += item.getProduct().getProdPrice() * item.getQuantity();
        }

        order.setTotalAmount(total);
        orderRepository.save(order);

        // ✅ Create OrderItems
        for (CartItem item : cartItems) {

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(item.getProduct());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getProduct().getProdPrice());

            orderItemRepository.save(orderItem);
        }

        return "Order placed successfully ✅";
    }
    

//    @Autowired
//    private RestTemplate restTemplate;
//
//    public String placeOrder(Long orderId, double amount) {
//
//        // ✅ Payment API URL
//        String url = "http://localhost:8082/payment/pay?orderId="
//                + orderId + "&amount=" + amount;
//
//        // ✅ Call payment service
//        PaymentResponse response =
//                restTemplate.postForObject(url, null, PaymentResponse.class);
//
//     // ✅ Check response
//             if ("SUCCESS".equals(response.getStatus())) {
//                 return "✅ Order placed successfully";
//             } else {
//                 return "❌ Payment failed, order not placed";
//             }
//         }
    @Autowired
    private PaymentClient paymentClient;

    public String placeOrder(Long orderId, double amount) {
    	System.out.println("✅ Calling Payment Service from Order Service...");

        PaymentResponse response =
                paymentClient.makePayment(orderId, amount);

        if ("SUCCESS".equals(response.getStatus())) {
            return "✅ Order placed successfully";
        } else {
            return "❌ Payment failed";
        }
    }

}
