package com.E_commerce_System.Repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.E_commerce_System.Entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
	
	List<Product> findByProdNameContaining(String name);

	List<Product> findByProdPriceBetween(double min, double max);
	
	Page<Product> findByProdNameContainingAndProdPriceBetween(
	        String name,
	        double min,
	        double max,
	        Pageable pageable);


}
