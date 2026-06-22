package com.E_commerce_System.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="Product")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long prodId;
	
	@NotBlank(message="Product Name should not be Blank")
	private String prodName;
	
	@Min(value=1,message="Price should be greater than 1")
    private double prodPrice;
	
	//@NotBlank(message = "Category is required")
    @ManyToOne
    @JsonIgnore 
    @JoinColumn(name = "category_id") // foreign key
    private Category category;
    
    private String imageUrl;


}
