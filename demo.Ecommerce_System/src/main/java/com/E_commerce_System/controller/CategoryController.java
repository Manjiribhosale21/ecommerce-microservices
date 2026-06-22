package com.E_commerce_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.E_commerce_System.Entity.Category;
import com.E_commerce_System.Service.CategoryService;

@RestController
@RequestMapping("/category")

public class CategoryController {
	

    @Autowired
    private CategoryService categoryService;

    // ✅ Create category
    @PostMapping
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        Category saved = categoryService.saveCategory(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

 // ✅ Get all categories
    @GetMapping
    public ResponseEntity<List<Category>> getAll() {
        List<Category> list = categoryService.getAllCategories();
        return ResponseEntity.ok(list);
    }

}
