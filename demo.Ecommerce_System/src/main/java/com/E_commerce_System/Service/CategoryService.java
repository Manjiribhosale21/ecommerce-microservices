package com.E_commerce_System.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.E_commerce_System.Entity.Category;
import com.E_commerce_System.Repository.CategoryRepository;
@Service
public class CategoryService {
	

	 @Autowired
	 private CategoryRepository categoryRepository;

	public Category saveCategory(Category category) {
		// TODO Auto-generated method stub
		return categoryRepository.save(category);
	}

	public List<Category> getAllCategories() {
		// TODO Auto-generated method stub
		return categoryRepository.findAll();
	}

}
