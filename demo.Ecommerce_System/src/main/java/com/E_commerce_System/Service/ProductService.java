package com.E_commerce_System.Service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.E_commerce_System.Dtos.ProductDto;
import com.E_commerce_System.Entity.Product;
import com.E_commerce_System.ExceptionHandling.ResourceNotFoundException;
import com.E_commerce_System.Repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	// entity to dto
	// DTO is used to avoid exposing internal DB structure
	public ProductDto toProductDto(Product product) {

		ProductDto dto = new ProductDto();

		dto.setId(product.getProdId());
		dto.setName(product.getProdName());
		dto.setPrice(product.getProdPrice());

		return dto; // ✅ correct
	}

	public Product addProduct(Product product) {
		// TODO Auto-generated method stub
		return productRepository.save(product);
	}

	public Product getProductById(Long prodId) {
		// TODO Auto-generated method stub
		return productRepository.findById(prodId)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found"));
	}

	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}

	public Product updateProducts(Long prodId, Product product) {
		// TODO Auto-generated method stub
		Product existing = productRepository.findById(prodId)
				.orElseThrow(() -> new RuntimeException("Product not found"));
		existing.setProdName(product.getProdName());
		existing.setCategory(product.getCategory());
		existing.setProdPrice(product.getProdPrice());
		return productRepository.save(existing);
	}

	public void deleteById(Long prodId) {
		// TODO Auto-generated method stub
		productRepository.deleteById(prodId);
	};

	public Page<ProductDto> getAllProducts(int page, int size, String sortBy, String direction) {

		// ✅ DEBUG PRINT
		System.out.println("SORT FIELD RECEIVED: [" + sortBy + "]");
		System.out.println("SORT FIELD RECEIVED: " + sortBy);

		// ✅ Validate sort field
		if (!List.of("prodId", "prodName", "prodPrice", "prodCategory").contains(sortBy)) {
			System.out.println("Invalid sort field, using default: prodId");
			sortBy = "prodId";
		}

		// ✅ Apply sorting direction
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Page<Product> productPage = productRepository.findAll(PageRequest.of(page, size, sort));

		return productPage.map(this::toProductDto);
	}
	
	public List<ProductDto> searchByName(String name) {
	    return productRepository.findByProdNameContaining(name)
	            .stream()
	            .map(this::toProductDto)
	            .toList();
	}
	
	public List<ProductDto> filterByPrice(double min, double max) {
	    return productRepository.findByProdPriceBetween(min, max)
	            .stream()
	            .map(this::toProductDto)
	            .toList();
	}
	
	public Page<ProductDto> advancedSearch(
	        String name,
	        double min,
	        double max,
	        int page,
	        int size,
	        String sortBy,
	        String direction) {

	    Sort sort = direction.equalsIgnoreCase("desc")
	            ? Sort.by(sortBy).descending()
	            : Sort.by(sortBy).ascending();

	    Pageable pageable = PageRequest.of(page, size, sort);

	    Page<Product> productPage =
	            productRepository
	                    .findByProdNameContainingAndProdPriceBetween(
	                            name, min, max, pageable);

	    return productPage.map(this::toProductDto);
	}

}
