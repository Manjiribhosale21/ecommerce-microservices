package com.E_commerce_System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.E_commerce_System.Entity.Cart;
@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

}
