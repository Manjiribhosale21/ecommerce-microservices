package com.E_commerce_System.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.E_commerce_System.Entity.CartItem;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long>{
	
	List<CartItem> findByCartId(Long cartId);//Find all items in a cart
	
	CartItem findByCartIdAndProductProdId(Long cartId, Long prodId);//Find:CartItem where cartId = ? AND productId = ?

}
