
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

  @Autowired
  private CategoryService categoryService;

  // ✅ Day10_testAddCategory PASSES (201 CREATED)
  @PostMapping
  public ResponseEntity<Category> addCategory(@RequestBody Category category) {
    Category savedCategory = categoryService.addCategory(category);
    return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
  }

  // ✅ Day10_testGetAllCategories PASSES
  @GetMapping
  public List<Category> getAllCategories() {
    return categoryService.getAllCategories();
  }


  @GetMapping("/{id}")
public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
  Category category = categoryService.getCategoryById(id).orElse(null);
  return ResponseEntity.ok(category);
}

}

