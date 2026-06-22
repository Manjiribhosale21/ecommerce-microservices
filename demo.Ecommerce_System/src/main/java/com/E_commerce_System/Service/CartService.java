package com.E_commerce_System.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.E_commerce_System.Dtos.CartItemDto;
import com.E_commerce_System.Entity.Cart;
import com.E_commerce_System.Entity.CartItem;
import com.E_commerce_System.Entity.Product;
import com.E_commerce_System.Repository.CartItemRepository;
import com.E_commerce_System.Repository.CartRepository;
import com.E_commerce_System.Repository.ProductRepository;

@Service
public class CartService {
	
	    @Autowired
	    private CartRepository cartRepository;

	    @Autowired
	    private ProductRepository productRepository;

	    @Autowired
	    private CartItemRepository cartItemRepository;

	    public String addToCart(Long cartId, Long productId, int qty) {

	        Cart cart = cartRepository.findById(cartId)
	                .orElseThrow(() -> new RuntimeException("Cart not found"));

	        Product product = productRepository.findById(productId)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        CartItem item = new CartItem();
	        item.setCart(cart);
	        item.setProduct(product);
	        item.setQuantity(qty);

	        cartItemRepository.save(item);

	        return "Product added to cart ✅";
	    }
	
	    public List<CartItemDto> viewCart(Long cartId) {

	        List<CartItem> items = cartItemRepository.findByCartId(cartId);

	        return items.stream().map(item -> {
	            CartItemDto dto = new CartItemDto();
	            dto.setProductName(item.getProduct().getProdName());
	            dto.setPrice(item.getProduct().getProdPrice());
	            dto.setQuantity(item.getQuantity());
	            return dto;
	        }).toList();
	    }
	  
	    
	    public String removeFromCart(Long cartId, Long productId) {

	        CartItem item =
	                cartItemRepository.findByCartIdAndProductProdId(cartId, productId);

	        if (item == null) {
	            throw new RuntimeException("Item not found in cart");
	        }

	        cartItemRepository.delete(item);

	        return "Product removed from cart ✅";
	    }
	    
	    public String updateQuantity(Long cartId, Long productId, int qty) {

	        CartItem item = cartItemRepository
	                .findByCartIdAndProductProdId(cartId, productId);

	        if (item != null) {
	            // ✅ update existing item
	            item.setQuantity(qty);
	            cartItemRepository.save(item);
	            return "Quantity updated ✅";
	        } else {
	            // ✅ create new item

	            Cart cart = cartRepository.findById(cartId)
	                    .orElseThrow(() -> new RuntimeException("Cart not found"));

	            Product product = productRepository.findById(productId)
	                    .orElseThrow(() -> new RuntimeException("Product not found"));

	            CartItem newItem = new CartItem();
	            newItem.setCart(cart);
	            newItem.setProduct(product);
	            newItem.setQuantity(qty);

	            cartItemRepository.save(newItem);

	            return "Item added to cart ✅";
	        }
	    }
	    
	    public double calculateTotal(Long cartId) {

	        List<CartItem> items = cartItemRepository.findByCartId(cartId);

	        double total = 0;

	        for (CartItem item : items) {
	            double price = item.getProduct().getProdPrice();
	            int qty = item.getQuantity();

	            total += price * qty;
	        }

	        return total;
	    }
}
