package com.E_commerce_System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.E_commerce_System.Entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Long>{

}
