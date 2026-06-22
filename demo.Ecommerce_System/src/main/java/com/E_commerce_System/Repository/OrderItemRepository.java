package com.E_commerce_System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.E_commerce_System.Entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long>{

}
