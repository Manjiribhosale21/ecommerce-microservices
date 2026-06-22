package com.E_commerce_System.controller;

import java.io.File;
import java.io.IOException;
import java.net.http.HttpRequest;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.E_commerce_System.Dtos.ProductDto;
import com.E_commerce_System.Entity.Product;
import com.E_commerce_System.Repository.ProductRepository;
import com.E_commerce_System.Service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Product")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@Autowired
	private ProductRepository productRepository;

	@PostMapping
	public ResponseEntity<ProductDto> add(@Valid @RequestBody Product product) {
		Product addproduct = productService.addProduct(product);
		ProductDto dto1 = productService.toProductDto(addproduct);
		return new ResponseEntity<>(dto1, HttpStatus.CREATED);
	}

	@GetMapping("/{prodId}")
	public ResponseEntity<ProductDto> getById(@PathVariable Long prodId) {
		Product getId = productService.getProductById(prodId);
		ProductDto dto2 = productService.toProductDto(getId);
		return new ResponseEntity<>(dto2, HttpStatus.OK);
	}

	@GetMapping
	public ResponseEntity<List<ProductDto>> getAll() {
		List<Product> getProducts = productService.getAllProducts();
		// stream()convert list to streammap()convert each objecttoList()collect back to
		// list
		List<ProductDto> dto3 = getProducts.stream().map(productService::toProductDto).toList();
		return new ResponseEntity<>(dto3, HttpStatus.OK);
	}

	@PutMapping("/{prodId}")
	public ResponseEntity<ProductDto> update(@PathVariable Long prodId, @RequestBody Product product) {
		Product updation = productService.updateProducts(prodId, product);
		ProductDto dto4 = productService.toProductDto(updation);
		return new ResponseEntity<>(dto4, HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/{prodId}")
	public ResponseEntity<Void> delete(@PathVariable Long prodId) {
		productService.deleteById(prodId);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/page")
	public ResponseEntity<Page<ProductDto>> getPaginated(@RequestParam int page, @RequestParam int size,
			@RequestParam(defaultValue = "prodId") String sortBy,
			@RequestParam(defaultValue = "asc") String direction) {

		Page<ProductDto> result = productService.getAllProducts(page, size, sortBy, direction);

		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	@GetMapping("/search")
	public ResponseEntity<List<ProductDto>> search(
	        @RequestParam String name) {

	    return new ResponseEntity<>(
	            productService.searchByName(name),
	            HttpStatus.OK);
	}
	
	@GetMapping("/filter/products")
	public ResponseEntity<List<ProductDto>> filter(
	        @RequestParam double min,
	        @RequestParam double max) {

	    return new ResponseEntity<>(
	            productService.filterByPrice(min, max),
	            HttpStatus.OK);
	}
	
	
	@GetMapping("/advanced")
	public ResponseEntity<Page<ProductDto>> advancedSearch(
	        @RequestParam(defaultValue = "") String name,
	        @RequestParam(defaultValue = "0") double min,
	        @RequestParam(defaultValue = "100000") double max,
	        @RequestParam int page,
	        @RequestParam int size,
	        @RequestParam(defaultValue = "prodId") String sortBy,
	        @RequestParam(defaultValue = "asc") String direction) {

	    return ResponseEntity.ok(
	            productService.advancedSearch(
	                    name, min, max, page, size, sortBy, direction)
	    );
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addProduct(
	        @RequestParam String name,
	        @RequestParam double price,
	        @RequestParam MultipartFile file
	) throws IOException {
		
		if (!file.getContentType().startsWith("image")) {
		    throw new RuntimeException("Only image files allowed ❌");
		}

	   // String fileName = file.getOriginalFilename();
		String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
	    String filePath = "uploads/" + fileName;


	    // ✅ save file to folder
	    file.transferTo(new File(filePath));

	    Product product = new Product();
	    product.setProdName(name);
	    product.setProdPrice(price);
	    product.setImageUrl(fileName); // save filename

	    productRepository.save(product);

	    return ResponseEntity.ok("Product added with image ✅");
	}


}
